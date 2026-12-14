package RestaurantBoundedContext.application;

import RestaurantBoundedContext.domain.MenuItem;
import RestaurantBoundedContext.domain.MenuRepository;
import RestaurantBoundedContext.domain.Money;

public class MenuApplicationService {
    private final MenuRepository menuRepository;

    public MenuApplicationService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public Money getItemPrice(String itemName) {
        return menuRepository.findByName(itemName)
                .map(MenuItem::getPrice)
                .orElseThrow(() -> new IllegalArgumentException("Item not on menu: " + itemName));
    }
}