package poscdl.carrinho_de_compras.domain.cart;

import poscdl.carrinho_de_compras.domain.payment.PaymentType;
import poscdl.carrinho_de_compras.domain.payment.DiscountPolicy;
import poscdl.carrinho_de_compras.domain.product.Product;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Entity
@Table(name = "carts")
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(
            mappedBy = "cart",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<CartItem> items = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private PaymentType paymentType = PaymentType.OUTRO;

    private BigDecimal subtotal = BigDecimal.ZERO;
    private BigDecimal total = BigDecimal.ZERO;

    public Cart() {}

    public Long getId() { return id; }

    public List<CartItem> getItems() { return items; }

    public PaymentType getPaymentType() { return paymentType; }

    public void setPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }

    public BigDecimal getSubtotal() { return subtotal; }

    public BigDecimal getTotal() { return total; }

    public void addItem(Product product, int quantity) {
        Optional<CartItem> existing = items.stream()
                .filter(i -> i.getProduct().getId().equals(product.getId()))
                .findFirst();
        if (existing.isPresent()) {
            CartItem item = existing.get();
            item.updateQuantity(item.getQuantity() + quantity);
        } else {
            CartItem item = new CartItem(this, product, quantity);
            items.add(item);
        }
    }

    public void removeItem(Long productId) {
        items.removeIf(i -> i.getProduct().getId().equals(productId));
    }

    public void updateItemQuantity(Long productId, int quantity) {
        items.stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst()
                .ifPresent(i -> i.updateQuantity(quantity));
    }

    public void recalculateTotals(DiscountPolicy discountPolicy) {
        this.subtotal = items.stream()
                .map(CartItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        this.total = discountPolicy.calculateTotal(this.subtotal);
    }
}