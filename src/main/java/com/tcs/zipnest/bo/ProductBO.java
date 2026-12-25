package com.tcs.zipnest.bo;

import java.util.List;
import com.tcs.zipnest.dao.ProductDao;
import com.tcs.zipnest.entity.Product;
import com.tcs.zipnest.exception.BusinessException;

/** Business rules for "product". Check the data here, then call the DAO. */
public class ProductBO {
    private final ProductDao dao;

    public ProductBO(ProductDao dao) {
        this.dao = dao;
    }

    public Product add(Product e) {
        validate(e);
        return dao.insert(e);
    }

    public Product getById(Long id) {
        return dao.findById(id)
                .orElseThrow(() -> new BusinessException("Product not found: " + id));
    }

    public List<Product> getAll() {
        return dao.findAll();
    }

    public void modify(Product e) {
        validate(e);
        if (!dao.update(e)) {
            throw new BusinessException("Product not found for update");
        }
    }

    public void remove(Long id) {
        if (!dao.deleteById(id)) {
            throw new BusinessException("Product not found: " + id);
        }
    }

    private void validate(Product e) {
        if (e == null) {
            throw new BusinessException("Product is missing");
        }
        if (e.getDarkStoreId() == null) {
            throw new BusinessException("dark_store_id is required");
        }
        if (e.getSampleProductId() == null) {
            throw new BusinessException("sample_product_id is required");
        }
        if (e.getMrpPaise() == null) {
            throw new BusinessException("mrp_paise is required");
        }
        if (e.getListedBy() == null) {
            throw new BusinessException("listed_by is required");
        }
    }
}
