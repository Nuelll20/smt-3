package app.model;

/**
 * Order (pemesanan produk oleh customer).
 */
public class Order {
    public int id;
    public int buyerId;
    public String status; // PENDING, PAID, CANCELLED, SHIPPED, COMPLETED
    public int total;

    @Override
    public String toString() {
        return String.format("Order{id=%d, buyerId=%d, status='%s', total=%d}", id, buyerId, status, total);
    }
}