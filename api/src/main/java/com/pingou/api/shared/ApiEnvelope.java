package com.pingou.api.shared;

public record ApiEnvelope<T>(

        String apiVersion,
        T data

) {

    public static <T> ApiEnvelope<T> of(String version, T data) {
        return new ApiEnvelope<>(version, data);
    }

}
