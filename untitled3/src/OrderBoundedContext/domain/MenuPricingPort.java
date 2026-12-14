package OrderBoundedContext.domain;

import java.util.Optional;

public interface MenuPricingPort {
    Optional<MoneyO> fetchPrice(String itemName);
}