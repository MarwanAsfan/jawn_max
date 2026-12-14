package OrderBoundedContext.presentation;

import OrderBoundedContext.application.OrderApplicationService;
import OrderBoundedContext.domain.Order;

public class OrderController {
    private final OrderApplicationService orderService;

    public OrderController(OrderApplicationService orderService) {
        this.orderService = orderService;
    }

    public record PlaceOrderRequest(String customer, String item) {}

    public String createOrder(PlaceOrderRequest request) {
        Order order = orderService.placeOrder(request.customer(), request.item());
        return "Order " + order.getId() + " for " + order.getItemName() +
                " costs " + order.getTotalPrice().amount() + " " + order.getTotalPrice().currency();
    }
}