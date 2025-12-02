package poscdl.carrinho_de_compras.service;

import poscdl.carrinho_de_compras.domain.cart.Cart;
import poscdl.carrinho_de_compras.domain.payment.*;
import poscdl.carrinho_de_compras.domain.product.Product;
import poscdl.carrinho_de_compras.dto.CartResponseDTO;
import poscdl.carrinho_de_compras.dto.CartItemRequestDTO;
import poscdl.carrinho_de_compras.dto.UpdatePaymentTypeRequestDTO;
import poscdl.carrinho_de_compras.dto.CartItemResponseDTO;

import org.springframework.stereotype.Service;
import poscdl.carrinho_de_compras.repository.CartRepository;

import java.util.stream.Collectors;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductService productService;

    public CartService(CartRepository cartRepository, ProductService productService) {
        this.cartRepository = cartRepository;
        this.productService = productService;
    }

    public CartResponseDTO createCart() {
        Cart cart = new Cart();
        cart = cartRepository.save(cart);
        return toResponseDTO(cart);
    }

    public CartResponseDTO getCart(Long id) {
        Cart cart = findCart(id);
        cart.recalculateTotals(resolveDiscountPolicy(cart.getPaymentType()));
        cartRepository.save(cart);
        return toResponseDTO(cart);
    }

    public CartResponseDTO addItem(Long cartId, CartItemRequestDTO dto) {
        Cart cart = findCart(cartId);
        Product product = productService.findEntityById(dto.getProductId());
        cart.addItem(product, dto.getQuantity());
        cart.recalculateTotals(resolveDiscountPolicy(cart.getPaymentType()));
        cart = cartRepository.save(cart);
        return toResponseDTO(cart);
    }

    public CartResponseDTO updateItemQuantity(Long cartId, CartItemRequestDTO dto) {
        Cart cart = findCart(cartId);
        cart.updateItemQuantity(dto.getProductId(), dto.getQuantity());
        cart.recalculateTotals(resolveDiscountPolicy(cart.getPaymentType()));
        cart = cartRepository.save(cart);
        return toResponseDTO(cart);
    }

    public CartResponseDTO removeItem(Long cartId, Long productId) {
        Cart cart = findCart(cartId);
        cart.removeItem(productId);
        cart.recalculateTotals(resolveDiscountPolicy(cart.getPaymentType()));
        cart = cartRepository.save(cart);
        return toResponseDTO(cart);
    }

    public CartResponseDTO updatePaymentType(Long cartId, UpdatePaymentTypeRequestDTO dto) {
        Cart cart = findCart(cartId);
        cart.setPaymentType(dto.getPaymentType());
        cart.recalculateTotals(resolveDiscountPolicy(cart.getPaymentType()));
        cart = cartRepository.save(cart);
        return toResponseDTO(cart);
    }

    private Cart findCart(Long id) {
        return cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart not found"));
    }

    private DiscountPolicy resolveDiscountPolicy(PaymentType paymentType) {
        if (paymentType == PaymentType.PIX) {
            return new PixDiscountPolicy();
        } else if (paymentType == PaymentType.CARTAO_1X) {
            return new Cartao1xDiscountPolicy();
        }
        return new NoDiscountPolicy();
    }

    private CartResponseDTO toResponseDTO(Cart cart) {
        CartResponseDTO dto = new CartResponseDTO();
        dto.setId(cart.getId());
        dto.setPaymentType(cart.getPaymentType());
        dto.setSubtotal(cart.getSubtotal());
        dto.setTotal(cart.getTotal());
        dto.setItems(
                cart.getItems().stream().map(item -> {
                    CartItemResponseDTO i = new CartItemResponseDTO();
                    i.setProductId(item.getProduct().getId());
                    i.setProductName(item.getProduct().getName());
                    i.setQuantity(item.getQuantity());
                    i.setUnitPrice(item.getUnitPrice());
                    i.setSubtotal(item.getSubtotal());
                    return i;
                }).collect(Collectors.toList())
        );
        return dto;
    }
}