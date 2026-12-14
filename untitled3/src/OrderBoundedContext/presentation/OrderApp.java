package OrderBoundedContext.presentation;


import OrderBoundedContext.application.OrderApplicationService;
import OrderBoundedContext.infrastructure.HttpMenuPricingAdapter;
import OrderBoundedContext.infrastructure.InMemoryOrderRepository;

public class OrderApp {
    public static void main(String[] args) {
        String restaurantServiceUrl = System.getenv().getOrDefault("RESTAURANT_SERVICE_URL", "http://localhost:8081");

        var repository = new InMemoryOrderRepository();
        var menuPricingAdapter = new HttpMenuPricingAdapter(restaurantServiceUrl);
        var service = new OrderApplicationService(repository, menuPricingAdapter);
        var controller = new OrderController(service);

        var request = new OrderController.PlaceOrderRequest("Ahmed", "pizza");
        System.out.println(controller.createOrder(request));
    }
}