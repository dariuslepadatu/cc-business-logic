package com.example.ccbusinesslogic.identity;

import java.util.UUID;

public final class UserContext {

    private static final ThreadLocal<IdentityClient.IdentityUser> CURRENT = new ThreadLocal<>();

    public static void set(IdentityClient.IdentityUser user) {
        CURRENT.set(user);
    }

    public static IdentityClient.IdentityUser get() {
        return CURRENT.get();
    }

    public static UUID userId() {
        return CURRENT.get().userId();
    }

    public static String username() {
        return CURRENT.get().username();
    }

    public static void clear() {
        CURRENT.remove();
    }
}