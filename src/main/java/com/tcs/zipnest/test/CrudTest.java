package com.tcs.zipnest.test;

import com.tcs.zipnest.config.DBConnection;
import com.tcs.zipnest.dao.CrudDao;
import com.tcs.zipnest.dao.jdbc.*;
import com.tcs.zipnest.entity.*;
import com.tcs.zipnest.enums.*;

import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.sql.Connection;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import java.util.function.Consumer;

/** Runs create, read, update, delete on all 24 DAOs, then rolls everything back. */
public class CrudTest {
    private static final Deque<Runnable> deletes = new ArrayDeque<>();
    private static int passed;

    public static void main(String[] args) throws Exception {
        try (Connection c = DBConnection.get()) {
            c.setAutoCommit(false);
            try {
                run(c);
                while (!deletes.isEmpty()) deletes.pop().run();
                System.out.println("PASSED: full CRUD on " + passed + " tables");
            } finally {
                c.rollback();
            }
        }
    }

    private static void run(Connection c) {
        LocalDate today = LocalDate.now();
        AppSetting setting = new AppSetting();
        setting.setSettingKey("test.key"); setting.setSettingValue("1");
        crud(new JdbcAppSettingDao(c), setting, AppSetting::getSettingKey, x -> x.setSettingValue("2"));

        // FRESH already exists as reference data, so replace it inside this rolled-back transaction
        JdbcExpiryStageDao stages = new JdbcExpiryStageDao(c);
        stages.deleteById(ExpiryStageCode.FRESH);
        ExpiryStage stage = new ExpiryStage();
        stage.setCode(ExpiryStageCode.FRESH); stage.setMinUsedPct(new BigDecimal("0.00"));
        stage.setDiscountPct(0); stage.setSortOrder((short) 1);
        crud(stages, stage, ExpiryStage::getCode, x -> x.setDiscountPct(5));

        User adminUser = user("9000000001", "a@test.in", UserRole.ADMIN);
        JdbcUserDao users = new JdbcUserDao(c);
        crud(users, adminUser, User::getId, x -> x.setFullName("Changed"));
        User managerUser = users.insert(user("9000000002", "m@test.in", UserRole.EMPLOYEE));
        deletes.addLast(() -> users.deleteById(managerUser.getId()));
        User customerUser = users.insert(user("9000000003", "c@test.in", UserRole.CUSTOMER));
        deletes.addLast(() -> users.deleteById(customerUser.getId()));

        RefreshToken token = new RefreshToken();
        token.setUserId(adminUser.getId()); token.setTokenHash("a".repeat(64));
        token.setExpiresAt(OffsetDateTime.now().plusDays(1));
        crud(new JdbcRefreshTokenDao(c), token, RefreshToken::getId, x -> x.setRevokedAt(OffsetDateTime.now().withNano(0)));

        Admin admin = new Admin();
        admin.setUserId(adminUser.getId()); admin.setAdminCode("ADM-T");
        crud(new JdbcAdminDao(c), admin, Admin::getUserId, x -> x.setDesignation("Head"));

        DarkStore store = new DarkStore();
        store.setCode("DS-T"); store.setName("Test store"); store.setAdminId(admin.getUserId());
        store.setAddressLine("Road 1"); store.setCity("Pune");
        store.setLatitude(new BigDecimal("18.500000")); store.setLongitude(new BigDecimal("73.800000"));
        crud(new JdbcDarkStoreDao(c), store, DarkStore::getId, x -> x.setName("Renamed"));

        Employee employee = new Employee();
        employee.setUserId(managerUser.getId()); employee.setEmployeeCode("EMP-T");
        employee.setRole(EmployeeRole.STORE_MANAGER); employee.setDarkStoreId(store.getId());
        employee.setApprovalStatus(EmployeeApprovalStatus.APPROVED);
        employee.setApprovedBy(admin.getUserId()); employee.setApprovedAt(OffsetDateTime.now().withNano(0));
        crud(new JdbcEmployeeDao(c), employee, Employee::getUserId, x -> x.setEmployeeCode("EMP-T2"));

        Customer customer = new Customer();
        customer.setUserId(customerUser.getId()); customer.setGender(CustomerGender.OTHER);
        crud(new JdbcCustomerDao(c), customer, Customer::getUserId, x -> x.setDateOfBirth(today.minusYears(20)));

        Category category = new Category();
        category.setName("Test category");
        crud(new JdbcCategoryDao(c), category, Category::getId, x -> x.setIsActive(false));

        SampleProduct sample = new SampleProduct();
        sample.setSku("SKU-T"); sample.setName("Milk"); sample.setCategoryId(category.getId());
        sample.setMrpPaise(5000L); sample.setCreatedBy(adminUser.getId());
        crud(new JdbcSampleProductDao(c), sample, SampleProduct::getId, x -> x.setBrand("Brand"));

        Product product = new Product();
        product.setDarkStoreId(store.getId()); product.setSampleProductId(sample.getId());
        product.setMrpPaise(5000L); product.setListedBy(managerUser.getId());
        crud(new JdbcProductDao(c), product, Product::getId, x -> x.setReorderLevel(20));

        Batch batch = new Batch();
        batch.setProductId(product.getId()); batch.setBatchNo("B1");
        batch.setReceivedQty(10); batch.setAvailableQty(10); batch.setReceivedBy(managerUser.getId());
        crud(new JdbcBatchDao(c), batch, Batch::getId, x -> x.setSupplierName("Supplier"));

        Offer offer = new Offer();
        offer.setBatchId(batch.getId()); offer.setStageCode(ExpiryStageCode.OFFER_1);
        offer.setDiscountPct(15); offer.setRequestedBy(managerUser.getId());
        crud(new JdbcOfferDao(c), offer, Offer::getId, x -> x.setValidUntil(today.plusDays(3)));

        ShelfPull pull = new ShelfPull();
        pull.setBatchId(batch.getId()); pull.setQuantity(1); pull.setReason(ShelfPullReason.DAMAGED);
        pull.setAction(ShelfPullAction.DISPOSE); pull.setRequestedBy(managerUser.getId());
        crud(new JdbcShelfPullDao(c), pull, ShelfPull::getId, x -> x.setNotes("note"));

        Address address = new Address();
        address.setCustomerId(customer.getUserId()); address.setFullName("Buyer"); address.setMobile("9000000003");
        address.setHouseNo("1"); address.setStreet("Street");
        address.setLatitude(new BigDecimal("18.510000")); address.setLongitude(new BigDecimal("73.810000"));
        crud(new JdbcAddressDao(c), address, Address::getId, x -> x.setLandmark("Park"));

        Cart cart = new Cart();
        cart.setCustomerId(customer.getUserId()); cart.setDarkStoreId(store.getId());
        JdbcCartDao carts = new JdbcCartDao(c);
        crud(carts, cart, Cart::getId, x -> x.setDarkStoreId(store.getId()));

        CartItem item = new CartItem();
        item.setCartId(cart.getId()); item.setProductId(product.getId()); item.setQuantity(1);
        crud(new JdbcCartItemDao(c), item, CartItem::getId, x -> x.setQuantity(2));

        Order order = new Order();
        order.setOrderNo("ZN-T-1"); order.setIdempotencyKey("key-1"); order.setCustomerId(customer.getUserId());
        order.setDarkStoreId(store.getId()); order.setAddressId(address.getId()); order.setDeliveryAddress("1 Street");
        order.setDistanceKm(new BigDecimal("1.20")); order.setEtaMinutes((short) 15);
        order.setMrpTotalPaise(5000L); order.setPayablePaise(5000L);
        crud(new JdbcOrderDao(c), order, Order::getId, x -> x.setStatus(OrderStatus.CONFIRMED));

        OrderItem line = new OrderItem();
        line.setOrderId(order.getId()); line.setProductId(product.getId()); line.setBatchId(batch.getId());
        line.setProductName("Milk"); line.setQuantity(1); line.setMrpPaise(5000L);
        line.setUnitPricePaise(5000L); line.setLineTotalPaise(5000L);
        crud(new JdbcOrderItemDao(c), line, OrderItem::getId, x -> x.setProductName("Milk 1L"));

        OrderStatusHistory history = new OrderStatusHistory();
        history.setOrderId(order.getId()); history.setStatus("PLACED");
        crud(new JdbcOrderStatusHistoryDao(c), history, OrderStatusHistory::getId, x -> x.setNote("ok"));

        Payment payment = new Payment();
        payment.setOrderId(order.getId()); payment.setMethod(PaymentMethod.UPI); payment.setAmountPaise(5000L);
        crud(new JdbcPaymentDao(c), payment, Payment::getId, x -> x.setStatus(PaymentStatus.SUCCESS));

        Refund refund = new Refund();
        refund.setPaymentId(payment.getId()); refund.setAmountPaise(100L);
        crud(new JdbcRefundDao(c), refund, Refund::getId, x -> x.setStatus(RefundStatus.COMPLETED));

        StockMovement movement = new StockMovement();
        movement.setBatchId(batch.getId()); movement.setType(StockMovementType.RECEIPT); movement.setQuantity(10);
        crud(new JdbcStockMovementDao(c), movement, StockMovement::getId, x -> x.setNote("received"));

        Notification notification = new Notification();
        notification.setUserId(adminUser.getId()); notification.setType(NotificationType.SYSTEM);
        notification.setTitle("Hi"); notification.setMessage("Test");
        crud(new JdbcNotificationDao(c), notification, Notification::getId, x -> x.setIsRead(true));
    }

    private static User user(String mobile, String email, UserRole role) {
        User u = new User();
        u.setFullName("Test"); u.setMobile(mobile); u.setEmail(email); u.setPasswordHash("hash"); u.setRole(role);
        return u;
    }

    /** Create, read, update now; delete is queued so children are removed before parents. */
    private static <T, ID> void crud(CrudDao<T, ID> dao, T entity, java.util.function.Function<T, ID> id, Consumer<T> change) {
        String table = entity.getClass().getSimpleName();
        dao.insert(entity);
        ID key = id.apply(entity);
        same(entity, dao.findById(key).orElseThrow(), table + " insert/read");
        check(!dao.findAll().isEmpty(), table + " findAll");
        change.accept(entity);
        check(dao.update(entity), table + " update");
        same(entity, dao.findById(key).orElseThrow(), table + " read after update");
        deletes.push(() -> {
            check(dao.deleteById(key), table + " delete");
            check(dao.findById(key).isEmpty(), table + " still present");
        });
        passed++;
    }

    /** Compares every getter; updated_at is set by the database so it is ignored. */
    private static void same(Object a, Object b, String label) {
        try {
            for (Method m : a.getClass().getMethods()) {
                if (m.getName().startsWith("get") && !m.getName().equals("getClass") && !m.getName().equals("getUpdatedAt")) {
                    Object x = m.invoke(a), y = m.invoke(b);
                    if (x instanceof OffsetDateTime t && y instanceof OffsetDateTime u) { x = t.toInstant(); y = u.toInstant(); }
                    check(Objects.equals(x, y), label + " " + m.getName() + ": " + x + " != " + y);
                }
            }
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    private static void check(boolean ok, String message) {
        if (!ok) throw new AssertionError(message);
    }
}
