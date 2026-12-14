package RestaurantBoundedContext.domain;

import java.util.Optional;

public interface MenuRepository {
    Optional<MenuItem> findByName(String name);
    void save(MenuItem item);
}