package com.tezza.lending.common.security;

public final class PermissionCodes {

    private PermissionCodes() {
    }

    public static final String PRODUCTS_READ = "products:read";
    public static final String PRODUCTS_WRITE = "products:write";
    public static final String CUSTOMERS_READ = "customers:read";
    public static final String CUSTOMERS_WRITE = "customers:write";
    public static final String LOANS_READ = "loans:read";
    public static final String LOANS_WRITE = "loans:write";
    public static final String NOTIFICATIONS_READ = "notifications:read";
    public static final String NOTIFICATIONS_MANAGE = "notifications:manage";
    public static final String USERS_MANAGE = "users:manage";

    public static final String[] ALL = {
            PRODUCTS_READ,
            PRODUCTS_WRITE,
            CUSTOMERS_READ,
            CUSTOMERS_WRITE,
            LOANS_READ,
            LOANS_WRITE,
            NOTIFICATIONS_READ,
            NOTIFICATIONS_MANAGE,
            USERS_MANAGE,
    };
}