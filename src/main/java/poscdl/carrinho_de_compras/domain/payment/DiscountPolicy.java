package poscdl.carrinho_de_compras.domain.payment;

import java.math.BigDecimal;

public interface DiscountPolicy {
    BigDecimal calculateTotal(BigDecimal subtotal);
}