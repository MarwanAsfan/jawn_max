package RestaurantBoundedContext.presentation;


import RestaurantBoundedContext.application.MenuApplicationService;
import RestaurantBoundedContext.domain.Money;

public class MenuController {
    private final MenuApplicationService menuService;

    public MenuController(MenuApplicationService menuService) {
        this.menuService = menuService;
    }

    // Framework-agnostic handler (can be wired to JDK HttpServer, Javalin, Undertow, etc.)
    public Money getPrice(String itemName) {
        return menuService.getItemPrice(itemName);
    }
}