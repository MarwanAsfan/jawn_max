package OrderBoundedContext.infrastructure;

import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import OrderBoundedContext.domain.MenuPricingPort;
import OrderBoundedContext.domain.MoneyO;
import OrderBoundedContext.domain.Order;
import OrderBoundedContext.domain.OrderRepository;

public class InMemoryOrderRepository implements OrderRepository {
    private final Map<UUID, Order> store = new ConcurrentHashMap<>();

    @Override
    public void save(Order order) {
        store.put(order.getId(), order);
    }
}

public class HttpMenuPricingAdapter implements MenuPricingPort {
    private final HttpClient httpClient;
    private final String baseUrl;

    public HttpMenuPricingAdapter(String baseUrl) {
        this.httpClient = HttpClient.newHttpClient();
        this.baseUrl = baseUrl;
    }

    @Override
    public Optional<MoneyO> fetchPrice(String itemName) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl + "/api/v1/menu/items/" + itemName + "/price"))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 404) {
                return Optional.empty();
            }
            if (response.statusCode() != 200) {
                throw new RuntimeException("Menu service error: HTTP " + response.statusCode());
            }

            // Expects plain format "120.0,EGP" (replace with Jackson/Gson if using JSON)
            String[] parts = response.body().split(",");
            return Optional.of(new MoneyO(new BigDecimal(parts[0].trim()), parts[1].trim()));
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch price for " + itemName, e);
        }
    }
}