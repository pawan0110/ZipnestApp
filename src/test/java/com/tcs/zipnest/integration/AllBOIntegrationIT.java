package com.tcs.zipnest.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

import org.junit.jupiter.api.Test;

import com.tcs.zipnest.bo.AddressBO;
import com.tcs.zipnest.bo.AdminBO;
import com.tcs.zipnest.bo.AppSettingBO;
import com.tcs.zipnest.bo.BatchBO;
import com.tcs.zipnest.bo.CartBO;
import com.tcs.zipnest.bo.CartItemBO;
import com.tcs.zipnest.bo.CategoryBO;
import com.tcs.zipnest.bo.CustomerBO;
import com.tcs.zipnest.bo.DarkStoreBO;
import com.tcs.zipnest.bo.EmployeeBO;
import com.tcs.zipnest.bo.ExpiryStageBO;
import com.tcs.zipnest.bo.NotificationBO;
import com.tcs.zipnest.bo.OfferBO;
import com.tcs.zipnest.bo.OrderBO;
import com.tcs.zipnest.bo.OrderItemBO;
import com.tcs.zipnest.bo.OrderStatusHistoryBO;
import com.tcs.zipnest.bo.PaymentBO;
import com.tcs.zipnest.bo.ProductBO;
import com.tcs.zipnest.bo.RefreshTokenBO;
import com.tcs.zipnest.bo.RefundBO;
import com.tcs.zipnest.bo.SampleProductBO;
import com.tcs.zipnest.bo.ShelfPullBO;
import com.tcs.zipnest.bo.StockMovementBO;
import com.tcs.zipnest.bo.UserBO;
import com.tcs.zipnest.config.DBConnection;
import com.tcs.zipnest.dao.jdbc.*;
import com.tcs.zipnest.entity.*;
import com.tcs.zipnest.enums.*;
import com.tcs.zipnest.exception.BusinessException;

/** All 24 BOs with the real DAOs and database. Everything is rolled back. */
class AllBOIntegrationIT {

    private final Deque<Runnable> removals = new ArrayDeque<>();

    @Test
    void allBosWorkWithTheDatabase() throws SQLException {
        try (Connection c = DBConnection.get()) {
            c.setAutoCommit(false);
            try {
                run(c);
                // children are removed before their parents
                while (!removals.isEmpty()) removals.pop().run();
            } finally {
                c.rollback();
            }
        }
    }

    private void run(Connection c) {
        LocalDate today = LocalDate.now();
        AppSetting setting = new AppSetting();
        setting.setSettingKey("test.key"); setting.setSettingValue("1");
        crud(new AppSettingBO(new JdbcAppSettingDao(c)), setting, AppSetting::getSettingKey, x -> x.setSettingValue("2"));

        // FRESH already exists as reference data, so replace it inside this rolled-back transaction
        JdbcExpiryStageDao stages = new JdbcExpiryStageDao(c);
        ExpiryStageBO stageBo = new ExpiryStageBO(stages);
        stages.deleteById(ExpiryStageCode.FRESH);
        ExpiryStage stage = new ExpiryStage();
        stage.setCode(ExpiryStageCode.FRESH); stage.setMinUsedPct(new BigDecimal("0.00"));
        stage.setDiscountPct(0); stage.setSortOrder((short) 1);
        crud(stageBo, stage, ExpiryStage::getCode, x -> x.setDiscountPct(5));

        User adminUser = user("9000000001", "a@test.in", UserRole.ADMIN);
        UserBO users = new UserBO(new JdbcUserDao(c));
        crud(users, adminUser, User::getId, x -> x.setFullName("Changed"));
        User managerUser = users.add(user("9000000002", "m@test.in", UserRole.EMPLOYEE));
        removals.addLast(() -> users.remove(managerUser.getId()));
        User customerUser = users.add(user("9000000003", "c@test.in", UserRole.CUSTOMER));
        removals.addLast(() -> users.remove(customerUser.getId()));

        RefreshToken token = new RefreshToken();
        token.setUserId(adminUser.getId()); token.setTokenHash("a".repeat(64));
        token.setExpiresAt(OffsetDateTime.now().plusDays(1));
        crud(new RefreshTokenBO(new JdbcRefreshTokenDao(c)), token, RefreshToken::getId, x -> x.setRevokedAt(OffsetDateTime.now().withNano(0)));

        Admin admin = new Admin();
        admin.setUserId(adminUser.getId()); admin.setAdminCode("ADM-T");
        crud(new AdminBO(new JdbcAdminDao(c)), admin, Admin::getUserId, x -> x.setDesignation("Head"));

        DarkStore store = new DarkStore();
        store.setCode("DS-T"); store.setName("Test store"); store.setAdminId(admin.getUserId());
        store.setAddressLine("Road 1"); store.setCity("Pune");
        store.setLatitude(new BigDecimal("18.500000")); store.setLongitude(new BigDecimal("73.800000"));
        crud(new DarkStoreBO(new JdbcDarkStoreDao(c)), store, DarkStore::getId, x -> x.setName("Renamed"));

        Employee employee = new Employee();
        employee.setUserId(managerUser.getId()); employee.setEmployeeCode("EMP-T");
        employee.setRole(EmployeeRole.STORE_MANAGER); employee.setDarkStoreId(store.getId());
        employee.setApprovalStatus(EmployeeApprovalStatus.APPROVED);
        employee.setApprovedBy(admin.getUserId()); employee.setApprovedAt(OffsetDateTime.now().withNano(0));
        crud(new EmployeeBO(new JdbcEmployeeDao(c)), employee, Employee::getUserId, x -> x.setEmployeeCode("EMP-T2"));

        Customer customer = new Customer();
        customer.setUserId(customerUser.getId()); customer.setGender(CustomerGender.OTHER);
        crud(new CustomerBO(new JdbcCustomerDao(c)), customer, Customer::getUserId, x -> x.setDateOfBirth(today.minusYears(20)));

        Category category = new Category();
        category.setName("Test category");
        crud(new CategoryBO(new JdbcCategoryDao(c)), category, Category::getId, x -> x.setIsActive(false));

        SampleProduct sample = new SampleProduct();
        sample.setSku("SKU-T"); sample.setName("Milk"); sample.setCategoryId(category.getId());
        sample.setMrpPaise(5000L); sample.setCreatedBy(adminUser.getId());
        crud(new SampleProductBO(new JdbcSampleProductDao(c)), sample, SampleProduct::getId, x -> x.setBrand("Brand"));

        Product product = new Product();
        product.setDarkStoreId(store.getId()); product.setSampleProductId(sample.getId());
        product.setMrpPaise(5000L); product.setListedBy(managerUser.getId());
        crud(new ProductBO(new JdbcProductDao(c)), product, Product::getId, x -> x.setReorderLevel(20));

        Batch batch = new Batch();
        batch.setProductId(product.getId()); batch.setBatchNo("B1");
        batch.setReceivedQty(10); batch.setAvailableQty(10); batch.setReceivedBy(managerUser.getId());
        crud(new BatchBO(new JdbcBatchDao(c)), batch, Batch::getId, x -> x.setSupplierName("Supplier"));

        Offer offer = new Offer();
        offer.setBatchId(batch.getId()); offer.setStageCode(ExpiryStageCode.OFFER_1);
        offer.setDiscountPct(15); offer.setRequestedBy(managerUser.getId());
        crud(new OfferBO(new JdbcOfferDao(c)), offer, Offer::getId, x -> x.setValidUntil(today.plusDays(3)));

        ShelfPull pull = new ShelfPull();
        pull.setBatchId(batch.getId()); pull.setQuantity(1); pull.setReason(ShelfPullReason.DAMAGED);
        pull.setAction(ShelfPullAction.DISPOSE); pull.setRequestedBy(managerUser.getId());
        crud(new ShelfPullBO(new JdbcShelfPullDao(c)), pull, ShelfPull::getId, x -> x.setNotes("note"));

        Address address = new Address();
        address.setCustomerId(customer.getUserId()); address.setFullName("Buyer"); address.setMobile("9000000003");
        address.setHouseNo("1"); address.setStreet("Street");
        address.setLatitude(new BigDecimal("18.510000")); address.setLongitude(new BigDecimal("73.810000"));
        crud(new AddressBO(new JdbcAddressDao(c)), address, Address::getId, x -> x.setLandmark("Park"));

        Cart cart = new Cart();
        cart.setCustomerId(customer.getUserId()); cart.setDarkStoreId(store.getId());
        CartBO carts = new CartBO(new JdbcCartDao(c));
        crud(carts, cart, Cart::getId, x -> x.setDarkStoreId(store.getId()));

        CartItem item = new CartItem();
        item.setCartId(cart.getId()); item.setProductId(product.getId()); item.setQuantity(1);
        crud(new CartItemBO(new JdbcCartItemDao(c)), item, CartItem::getId, x -> x.setQuantity(2));

        Order order = new Order();
        order.setOrderNo("ZN-T-1"); order.setIdempotencyKey("key-1"); order.setCustomerId(customer.getUserId());
        order.setDarkStoreId(store.getId()); order.setAddressId(address.getId()); order.setDeliveryAddress("1 Street");
        order.setDistanceKm(new BigDecimal("1.20")); order.setEtaMinutes((short) 15);
        order.setMrpTotalPaise(5000L); order.setPayablePaise(5000L);
        crud(new OrderBO(new JdbcOrderDao(c)), order, Order::getId, x -> x.setStatus(OrderStatus.CONFIRMED));

        OrderItem line = new OrderItem();
        line.setOrderId(order.getId()); line.setProductId(product.getId()); line.setBatchId(batch.getId());
        line.setProductName("Milk"); line.setQuantity(1); line.setMrpPaise(5000L);
        line.setUnitPricePaise(5000L); line.setLineTotalPaise(5000L);
        crud(new OrderItemBO(new JdbcOrderItemDao(c)), line, OrderItem::getId, x -> x.setProductName("Milk 1L"));

        OrderStatusHistory history = new OrderStatusHistory();
        history.setOrderId(order.getId()); history.setStatus("PLACED");
        crud(new OrderStatusHistoryBO(new JdbcOrderStatusHistoryDao(c)), history, OrderStatusHistory::getId, x -> x.setNote("ok"));

        Payment payment = new Payment();
        payment.setOrderId(order.getId()); payment.setMethod(PaymentMethod.UPI); payment.setAmountPaise(5000L);
        crud(new PaymentBO(new JdbcPaymentDao(c)), payment, Payment::getId, x -> x.setStatus(PaymentStatus.SUCCESS));

        Refund refund = new Refund();
        refund.setPaymentId(payment.getId()); refund.setAmountPaise(100L);
        crud(new RefundBO(new JdbcRefundDao(c)), refund, Refund::getId, x -> x.setStatus(RefundStatus.COMPLETED));

        StockMovement movement = new StockMovement();
        movement.setBatchId(batch.getId()); movement.setType(StockMovementType.RECEIPT); movement.setQuantity(10);
        crud(new StockMovementBO(new JdbcStockMovementDao(c)), movement, StockMovement::getId, x -> x.setNote("received"));

        Notification notification = new Notification();
        notification.setUserId(adminUser.getId()); notification.setType(NotificationType.SYSTEM);
        notification.setTitle("Hi"); notification.setMessage("Test");
        crud(new NotificationBO(new JdbcNotificationDao(c)), notification, Notification::getId, x -> x.setIsRead(true));
    }

    private static User user(String mobile, String email, UserRole role) {
        User u = new User();
        u.setFullName("Test"); u.setMobile(mobile); u.setEmail(email); u.setPasswordHash("hash"); u.setRole(role);
        return u;
    }

    /** add, getById, getAll and modify now; remove is queued. */
    private <T, ID> void crud(Object bo, T entity, Function<T, ID> id, Consumer<T> change) {
        String name = bo.getClass().getSimpleName();
        call(bo, "add", entity);
        ID key = id.apply(entity);
        assertEquals(key, id.apply(read(bo, key)), name + " getById");
        assertTrue(!((List<?>) call(bo, "getAll")).isEmpty(), name + " getAll");
        change.accept(entity);
        call(bo, "modify", entity);
        assertSame(entity, read(bo, key), name + " modify");
        removals.push(() -> {
            call(bo, "remove", key);
            assertThrows(BusinessException.class, () -> read(bo, key), name + " remove");
        });
    }

    @SuppressWarnings("unchecked")
    private <T> T read(Object bo, Object key) {
        return (T) call(bo, "getById", key);
    }

    private Object call(Object bo, String method, Object... args) {
        for (Method m : bo.getClass().getMethods()) {
            if (m.getName().equals(method)) {
                try {
                    return m.invoke(bo, args);
                } catch (InvocationTargetException e) {
                    throw (RuntimeException) e.getCause();
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException(e);
                }
            }
        }
        throw new IllegalStateException("No method " + method);
    }

    /** Compares every getter; updatedAt is set by the database. */
    private static void assertSame(Object expected, Object actual, String label) {
        for (Method m : expected.getClass().getMethods()) {
            if (m.getName().startsWith("get") && !m.getName().equals("getClass") && !m.getName().equals("getUpdatedAt")) {
                try {
                    Object x = m.invoke(expected), y = m.invoke(actual);
                    if (x instanceof OffsetDateTime a && y instanceof OffsetDateTime b) { x = a.toInstant(); y = b.toInstant(); }
                    assertEquals(x, y, label + " " + m.getName());
                } catch (ReflectiveOperationException e) {
                    throw new IllegalStateException(e);
                }
            }
        }
    }
}
