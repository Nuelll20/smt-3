package app.service;

import app.dao.ShopDao;
import app.dao.UserDao;
import app.model.Role;
import app.model.Shop;
import app.model.User;

import java.util.List;

/**
 * AdminService — operasi untuk ADMIN (buat user, buat toko, lihat semua toko).
 */
public class AdminService {
    private final UserDao userDao = new UserDao();
    private final ShopDao shopDao = new ShopDao();

    public User createUser(String username, String password, Role role) {
        int id = userDao.create(username, app.utils.PasswordUtil.hash(password), role);
        return userDao.findById(id);
    }

    public Shop createShop(String name, int ownerId) {
        int id = shopDao.create(name, ownerId);
        return shopDao.findByOwner(ownerId);
    }

    public List<Shop> listShops() {
        return shopDao.findAll();
    }
}