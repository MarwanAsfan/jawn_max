package RestaurantBoundedContext.presentation;

import RestaurantBoundedContext.application.MenuApplicationService;
import RestaurantBoundedContext.infrastructure.InMemoryMenuRepository;

public class RestaurantApp {
    public static void main(String[] args) {
        var repository = new InMemoryMenuRepository();
        var service = new MenuApplicationService(repository);
        var controller = new MenuController(service);

        System.out.println(controller.getPrice("pizza"));
    }
}