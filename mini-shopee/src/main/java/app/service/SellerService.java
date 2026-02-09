package app.service;

import app.dao.ProductDao;
import app.dao.ShopDao;
import app.model.Product;
import app.model.Shop;

import java.util.List;

/**
 * SellerService — operasi yang dapat dilakukan oleh SELLER (toko & produk).
 */
public class SellerService {
    private final ShopDao shopDao = new ShopDao();
    private final ProductDao productDao = new ProductDao();

    public Shop myShop(int ownerId) {
        return shopDao.findByOwner(ownerId);
    }

    public int addProduct(int ownerId, String name, int price, int stock) {
        Shop s = myShop(ownerId);
        if (s == null)
            throw new RuntimeException("Seller belum punya toko.");
        return productDao.create(s.id, name, price, stock);
    }

    public List<Product> myProducts(int ownerId) {
        Shop s = myShop(ownerId);
        return s == null ? List.of() : productDao.byShop(s.id);
    }
}