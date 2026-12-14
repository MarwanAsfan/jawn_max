package RestaurantBoundedContext.infrastructure;
import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import RestaurantBoundedContext.domain.MenuItem;
import RestaurantBoundedContext.domain.MenuRepository;
import RestaurantBoundedContext.domain.Money;

public class InMemoryMenuRepository implements MenuRepository {
    private final Map<String, MenuItem> store = new ConcurrentHashMap<>();

    public InMemoryMenuRepository() {
        save(new MenuItem("pizza", new Money(BigDecimal.valueOf(120.0), "EGP")));
        save(new MenuItem("burger", new Money(BigDecimal.valueOf(90.0), "EGP")));
    }

    @Override
    public Optional<MenuItem> findByName(String name) {
        return Optional.ofNullable(store.get(name.toLowerCase()));
    }

    @Override
    public void save(MenuItem item) {
        store.put(item.getName(), item);
    }
}