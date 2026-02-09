package app;

import app.model.Role;
import app.model.User;
import app.model.Product;
import app.service.*;
import app.utils.InputUtil;
import app.utils.MenuUtil;

import java.util.List;

/**
 * App.java — Entry point CLI Mini‑Shopee
 *
 * Menyediakan 3 menu sesuai role: ADMIN, SELLER, CUSTOMER.
 * Login awal (seed dari DB.java):
 *  - Admin   : admin / admin123
 *  - Seller  : seller1 / seller123
 *  - Customer: budi / user123
 */
public class App {
    private static final AuthService auth = new AuthService();
    private static final AdminService adminService = new AdminService();
    private static final SellerService sellerService = new SellerService();
    private static final CustomerService customerService = new CustomerService();

    public static void main(String[] args) {
        // Paksa inisialisasi DB (static initializer)
        try { Class.forName("app.config.DB"); } catch (Exception ignored) {}

        System.out.println("Mini‑Shopee — CLI");
        while (true) {
            MenuUtil.title("AUTH");
            System.out.println("1) Login");
            System.out.println("2) Register Customer");
            System.out.println("0) Exit");
            int ch = InputUtil.askInt("Pilih: ");
            switch (ch) {
                case 0 -> { System.out.println("Bye."); return; }
                case 1 -> doLogin();
                case 2 -> doRegisterCustomer();
                default -> System.out.println("Menu tidak dikenal.");
            }
        }
    }

    private static void doRegisterCustomer() {
        String u = InputUtil.ask("Username: ");
        String p = InputUtil.ask("Password: ");
        User created = auth.register(u, p, Role.CUSTOMER);
        System.out.println("Akun dibuat: " + created.username + " (CUSTOMER)");
        InputUtil.pause("Enter untuk lanjut...");
    }

    private static void doLogin() {
        String u = InputUtil.ask("Username: ");
        String p = InputUtil.ask("Password: ");
        User user = auth.login(u, p);
        if (user == null) { System.out.println("Login gagal."); return; }
        System.out.println("Login sebagai: " + user.role + " (" + user.username + ")");
        switch (user.role) {
            case ADMIN -> adminMenu(user);
            case SELLER -> sellerMenu(user);
            case CUSTOMER -> customerMenu(user);
        }
    }

    // ====================== ADMIN ======================
    private static void adminMenu(User user) {
        while (true) {
            MenuUtil.title("ADMIN MENU");
            System.out.println("1) Buat user");
            System.out.println("2) Buat toko untuk seller");
            System.out.println("3) Lihat semua toko");
            System.out.println("9) Logout");
            int ch = InputUtil.askInt("Pilih: ");
            if (ch == 9) return;
            try {
                switch (ch) {
                    case 1 -> {
                        String u = InputUtil.ask("Username: ");
                        String p = InputUtil.ask("Password: ");
                        String r = InputUtil.ask("Role (ADMIN/SELLER/CUSTOMER): ");
                        Role role = Role.valueOf(r.trim().toUpperCase());
                        var created = adminService.createUser(u, p, role);
                        System.out.println("User dibuat id=" + created.id);
                    }
                    case 2 -> {
                        int ownerId = InputUtil.askInt("Owner user id (SELLER): ");
                        String name = InputUtil.ask("Nama toko: ");
                        var shop = adminService.createShop(name, ownerId);
                        System.out.println("Toko dibuat id=" + shop.id + " untuk seller=" + ownerId);
                    }
                    case 3 -> adminService.listShops().forEach(s ->
                            System.out.println(s.id + " - " + s.name + " (owner=" + s.ownerId + ")"));
                    default -> System.out.println("Menu tidak dikenal.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            InputUtil.pause("Enter untuk lanjut...");
        }
    }

    // ====================== SELLER ======================
    private static void sellerMenu(User user) {
        while (true) {
            MenuUtil.title("SELLER MENU");
            System.out.println("1) Lihat tokoku");
            System.out.println("2) Tambah produk");
            System.out.println("3) Lihat produkku");
            System.out.println("9) Logout");
            int ch = InputUtil.askInt("Pilih: ");
            if (ch == 9) return;
            try {
                switch (ch) {
                    case 1 -> {
                        var shop = sellerService.myShop(user.id);
                        System.out.println(shop == null ? "Belum punya toko, minta admin buatkan." : ("Toko: " + shop.name + " (id=" + shop.id + ")"));
                    }
                    case 2 -> {
                        String name = InputUtil.ask("Nama produk: ");
                        int price = InputUtil.askInt("Harga (Rp): ");
                        int stock = InputUtil.askInt("Stok: ");
                        int pid = sellerService.addProduct(user.id, name, price, stock);
                        System.out.println("Produk dibuat id=" + pid);
                    }
                    case 3 -> sellerService.myProducts(user.id).forEach(p ->
                            System.out.println(p.id + " - " + p.name + " Rp" + p.price + " stok=" + p.stock));
                    default -> System.out.println("Menu tidak dikenal.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            InputUtil.pause("Enter untuk lanjut...");
        }
    }

    // ====================== CUSTOMER ======================
    private static void customerMenu(User user) {
        while (true) {
            MenuUtil.title("CUSTOMER MENU");
            System.out.println("1) Lihat semua produk");
            System.out.println("2) Tambah ke keranjang");
            System.out.println("3) Lihat keranjang");
            System.out.println("4) Checkout");
            System.out.println("9) Logout");
            int ch = InputUtil.askInt("Pilih: ");
            if (ch == 9) return;
            try {
                switch (ch) {
                    case 1 -> {
                        List<Product> all = customerService.browse();
                        if (all.isEmpty()) System.out.println("Belum ada produk.");
                        else all.forEach(p -> System.out.println(p.id + " - " + p.name + " Rp" + p.price + " stok=" + p.stock));
                    }
                    case 2 -> {
                        int pid = InputUtil.askInt("Product id: ");
                        int qty = InputUtil.askInt("Qty: ");
                        customerService.addToCart(user.id, pid, qty);
                        System.out.println("Ditambahkan ke keranjang.");
                    }
                    case 3 -> {
                        var lines = customerService.viewCart(user.id);
                        if (lines.isEmpty()) System.out.println("Keranjang kosong");
                        else lines.forEach(System.out::println);
                    }
                    case 4 -> {
                        int orderId = customerService.checkout(user.id);
                        System.out.println("Order dibuat id=" + orderId + " (status=PENDING)");
                    }
                    default -> System.out.println("Menu tidak dikenal.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            InputUtil.pause("Enter untuk lanjut...");
        }
    }
}
