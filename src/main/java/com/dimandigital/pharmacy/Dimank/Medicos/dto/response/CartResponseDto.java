package com.dimandigital.pharmacy.Dimank.Medicos.dto.response;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.Cart;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartResponseDto {
        private UUID cartId;
        private List<CartItemResponseDto> items;
        private boolean checkOut;

        public static CartResponseDto fromEntity(Cart cart) {
                List<CartItemResponseDto> itemDtos = cart.getItems().stream().map(i -> new CartItemResponseDto(
                                i.getId(),
                                i.getMedicine().getName(),
                                i.getQuantity(),
                                i.getMedicine().getCurrentSellingPrice())).toList();
                return CartResponseDto.builder()
                                .cartId(cart.getId())
                                .items(itemDtos)
                                .checkOut(false)
                                .build();
        }
}
