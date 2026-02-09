package app.service;

import app.dao.UserDao;
import app.model.Role;
import app.model.User;
import app.utils.PasswordUtil;

/**
 * AuthService — registrasi & login user.
 */
public class AuthService {
    private final UserDao userDao = new UserDao();

    public User register(String username, String password, Role role) {
        int id = userDao.create(username, PasswordUtil.hash(password), role);
        return userDao.findById(id);
    }

    public User login(String username, String password) {
        User u = userDao.findByUsername(username);
        if (u == null)
            return null;
        return PasswordUtil.hash(password).equals(u.passwordHash) ? u : null;
    }
}