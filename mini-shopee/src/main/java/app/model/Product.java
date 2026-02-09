// ===== File: src/main/java/app/model/Product.java =====
package app.model;

/**
 * Produk yang dijual di toko.
 */
public class Product {
    public int id;
    public int shopId;
    public String name;
    public int price; // dalam rupiah
    public int stock;

    @Override
    public String toString() {
        return String.format("Product{id=%d, name='%s', price=%d, stock=%d}", id, name, price, stock);
    }
}