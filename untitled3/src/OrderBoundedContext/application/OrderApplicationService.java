package OrderBoundedContext.application;

import OrderBoundedContext.domain.MenuPricingPort;
import OrderBoundedContext.domain.MoneyO;
import OrderBoundedContext.domain.Order;
import OrderBoundedContext.domain.OrderRepository;

public class OrderApplicationService {
    private final OrderRepository orderRepository;
    private final MenuPricingPort menuPricingPort;

    public OrderApplicationService(OrderRepository orderRepository, MenuPricingPort menuPricingPort) {
        this.orderRepository = orderRepository;
        this.menuPricingPort = menuPricingPort;
    }

    public Order placeOrder(String customer, String item) {
        MoneyO price = menuPricingPort.fetchPrice(item)
                .orElseThrow(() -> new IllegalArgumentException("Error: not on the menu"));

        Order order = Order.place(customer, item, price);
        orderRepository.save(order);
        return order;
    }
}