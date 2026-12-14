
import java.math.BigDecimal;
import java.util.Optional;

import OrderBoundedContext.application.OrderApplicationService;
import OrderBoundedContext.domain.MenuPricingPort;
import OrderBoundedContext.infrastructure.InMemoryOrderRepository;
import OrderBoundedContext.presentation.OrderController;
import OrderBoundedContext.domain.MoneyO;
import RestaurantBoundedContext.application.MenuApplicationService;
import RestaurantBoundedContext.domain.Money;
import RestaurantBoundedContext.infrastructure.InMemoryMenuRepository;
import RestaurantBoundedContext.presentation.MenuController;


public class Main {

    public static void main(String[] args) {
        // 1. Wire Restaurant Bounded Context
        var menuRepo = new InMemoryMenuRepository();
        var menuService = new MenuApplicationService(menuRepo);
        var menuController = new MenuController(menuService);

        // 2. Wire Order Bounded Context with an in-process ACL adapter (replaces HTTP for local testing)
        MenuPricingPort inProcessMenuAdapter = itemName -> {
            try {
                var restaurantPrice = menuController.getPrice(itemName);
                return Optional.of(new MoneyO(
                        restaurantPrice.amount(),
                        restaurantPrice.currency()
                ));
            } catch (IllegalArgumentException e) {
                return Optional.empty();
            }
        };

        var orderRepo = new InMemoryOrderRepository();
        var orderService = new OrderApplicationService(orderRepo, inProcessMenuAdapter);
        var orderController = new OrderController(orderService);

        // --- Test 1: Fetch valid menu price ---
        var pizzaPrice = menuController.getPrice("pizza");
        assertEquals(BigDecimal.valueOf(120.0), pizzaPrice.amount(), "Pizza price should be 120.0");
        assertEquals("EGP", pizzaPrice.currency(), "Currency should be EGP");
        System.out.println("[PASS] Test 1: Fetch valid menu price");

        // --- Test 2: Place valid order ---
        var orderResponse = orderController.createOrder(new OrderController.PlaceOrderRequest("Ahmed", "burger"));
        assertTrue(orderResponse.contains("burger") && orderResponse.contains("90.0 EGP"),
                "Order confirmation should include item and price");
        System.out.println("[PASS] Test 2: Place valid order -> " + orderResponse);

        // --- Test 3: Order item not on menu ---
        assertThrows(IllegalArgumentException.class, () ->
                        orderController.createOrder(new OrderController.PlaceOrderRequest("Ahmed", "sushi")),
                "Ordering unknown item should fail"
        );
        System.out.println("[PASS] Test 3: Reject item not on menu");

        // --- Test 4: Blank customer name ---
        assertThrows(IllegalArgumentException.class, () ->
                        orderController.createOrder(new OrderController.PlaceOrderRequest("   ", "pizza")),
                "Blank customer name should fail"
        );
        System.out.println("[PASS] Test 4: Reject blank customer name");

        // --- Test 5: Negative price invariant ---
        assertThrows(IllegalArgumentException.class, () ->
                        new Money(BigDecimal.valueOf(-10), "EGP"),
                "Negative price should fail"
        );
        System.out.println("[PASS] Test 5: Reject negative price");

        System.out.println("\nAll tests passed.");
    }

    // Minimal assertion helpers (no JUnit required)
    private static void assertEquals(Object expected, Object actual, String message) {
        if (!expected.equals(actual)) {
            throw new AssertionError(message + " | Expected: " + expected + ", Actual: " + actual);
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertThrows(Class<? extends Throwable> expectedType, Runnable action, String message) {
        try {
            action.run();
        } catch (Throwable t) {
            if (expectedType.isInstance(t)) return;
            throw new AssertionError(message + " | Unexpected exception: " + t);
        }
        throw new AssertionError(message + " | Expected " + expectedType.getSimpleName() + " but nothing was thrown");
    }
}