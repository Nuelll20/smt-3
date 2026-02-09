// ===== File: src/main/java/app/model/Shop.java =====
package app.model;

/**
 * Representasi toko yang dimiliki oleh SELLER.
 */
public class Shop {
    public int id;
    public String name;
    public int ownerId;

    @Override
    public String toString() {
        return String.format("Shop{id=%d, name='%s', ownerId=%d}", id, name, ownerId);
    }
}