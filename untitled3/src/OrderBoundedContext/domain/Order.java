package OrderBoundedContext.domain;

import java.util.UUID;

public class Order {
    private final UUID id;
    private final String customerName;
    private final String itemName;
    private final MoneyO totalPrice;

    private Order(UUID id, String customerName, String itemName, MoneyO totalPrice) {
        this.id = id;
        this.customerName = customerName;
        this.itemName = itemName;
        this.totalPrice = totalPrice;
    }

    public static Order place(String customerName, String itemName, MoneyO price) {
        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("Customer name is required");
        }
        return new Order(UUID.randomUUID(), customerName, itemName, price);
    }

    public UUID getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getItemName() { return itemName; }
    public MoneyO getTotalPrice() { return totalPrice; }
}
