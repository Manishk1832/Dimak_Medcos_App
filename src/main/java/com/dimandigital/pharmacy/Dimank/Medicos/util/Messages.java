package com.dimandigital.pharmacy.Dimank.Medicos.util;

public final class Messages {

    private Messages() {
    }

    // Generic
    public static final String OK = "OK";
    public static final String UPDATED = "Updated";
    public static final String CREATED = "Created";
    public static final String DELETED = "Deleted";

    // Errors
    public static final String ERR_CART_NOT_FOUND = "Cart not found";
    public static final String ERR_MEDICINE_NOT_FOUND = "Medicine not found";
    public static final String ERR_AUTH_USER_NOT_FOUND = "Authenticated user not found";
    public static final String ERR_INSUFFICIENT_PERMISSIONS = "Insufficient permissions";

    // Cart
    public static final String CART_ITEM_ADDED = "Item added";
    public static final String CART_UPDATED = "Cart updated";
    public static final String CART_ITEM_REMOVED = "Item removed";
    public static final String CART_CLEARED = "Cart cleared";
    public static final String CART_DELETED = "Cart deleted";

    // Order
    public static final String ORDER_CREATED = "Order created";
    public static final String ORDER_NOT_FOUND = "Order not found";
}
