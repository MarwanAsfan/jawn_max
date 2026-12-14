package RestaurantBoundedContext.domain;

public class MenuItem {
    private final String name;
    private Money price;

    public MenuItem(String name, Money price) {
        this.name = name.toLowerCase();
        this.price = price;
    }

    public void updatePrice(Money newPrice) {
        this.price = newPrice;
    }

    public String getName() { return name; }
    public Money getPrice() { return price; }
}
