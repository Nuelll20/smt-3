package app.model;


/**
* Item yang termasuk dalam sebuah order.
*/
public class OrderItem {
public int id;
public int orderId;
public int productId;
public int qty;
public int price;


@Override
public String toString() {
return String.format("OrderItem{id=%d, orderId=%d, productId=%d, qty=%d, price=%d}", id, orderId, productId, qty, price);
}
}