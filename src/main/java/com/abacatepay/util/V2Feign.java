package com.abacatepay.util;

import feign.FeignException;

import java.util.function.Function;
import java.util.function.Supplier;

public final class V2Feign {

    private V2Feign() {
    }

    public static <T> T call(Supplier<T> supplier, Function<String, T> onError) {
        try {
            return supplier.get();
        } catch (IllegalArgumentException | FeignException e) {
            return onError.apply(e.getMessage());
        }
    }
}
