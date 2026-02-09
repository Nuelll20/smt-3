package app.model;

/**
 * Item yang disimpan di keranjang belanja customer.
 */
public class CartItem {
    public int id;
    public int buyerId;
    public int productId;
    public int qty;

    @Override
    public String toString() {
        return String.format("CartItem{id=%d, buyerId=%d, productId=%d, qty=%d}", id, buyerId, productId, qty);
    }
}