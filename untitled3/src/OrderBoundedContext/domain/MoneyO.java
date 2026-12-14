package OrderBoundedContext.domain;

import java.math.BigDecimal;

public record MoneyO(BigDecimal amount, String currency) {}
