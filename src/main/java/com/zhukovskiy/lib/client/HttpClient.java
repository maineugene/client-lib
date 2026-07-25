package com.zhukovskiy.lib.client;

import com.fasterxml.jackson.core.type.TypeReference;
import org.asynchttpclient.Request;

import java.io.Closeable;
import java.util.concurrent.CompletableFuture;

/**
 * HTTP Client interface for executing asynchronous network requests.
 * Provides a non-blocking API to perform standard HTTP methods, leveraging
 * {@link CompletableFuture} to handle responses asynchronously. Response payloads
 * are automatically deserialized into target types using Jackson's {@link TypeReference}.
 * Implementations are expected to manage underlying network resources and must
 * properly release them when {@link #close()} is invoked.
 */
public interface HttpClient extends Closeable {

    /**
     * Sends an asynchronous HTTP GET request.
     *
     * @param request the pre-configured HTTP request to execute
     * @param typeReference the Jackson type token representing the expected response type
     * @param <T> the target type of the response body
     * @return a CompletableFuture tracking the deserialized response result or carrying an exception
     */
    <T> CompletableFuture<T> sendGetRequest(Request request,
                                            TypeReference<T> typeReference);

    /**
     * Sends an asynchronous HTTP POST request.
     *
     * @param request the pre-configured HTTP request to execute
     * @param typeReference the Jackson type token representing the expected response type
     * @param <T> the target type of the response body
     * @return a CompletableFuture tracking the deserialized response result or carrying an exception
     */
    <T> CompletableFuture<T> sendPostRequest(Request request,
                                             TypeReference<T> typeReference);

    /**
     * Sends an asynchronous HTTP PUT request.
     *
     * @param request the pre-configured HTTP request to execute
     * @param typeReference the Jackson type token representing the expected response type
     * @param <T> the target type of the response body
     * @return a CompletableFuture tracking the deserialized response result or carrying an exception
     */
    <T> CompletableFuture<T> sendPutRequest(Request request,
                                            TypeReference<T> typeReference);

    /**
     * Sends an asynchronous HTTP PATCH request.
     *
     * @param request the pre-configured HTTP request to execute
     * @param typeReference the Jackson type token representing the expected response type
     * @param <T> the target type of the response body
     * @return a CompletableFuture tracking the deserialized response result or carrying an exception
     */
    <T> CompletableFuture<T> sendPatchRequest(Request request,
                                              TypeReference<T> typeReference);

    /**
     * Sends an asynchronous HTTP DELETE request.
     *
     * @param request the pre-configured HTTP request to execute
     * @param typeReference the Jackson type token representing the expected response type
     * @param <T> the target type of the response body
     * @return a CompletableFuture tracking the deserialized response result or carrying an exception
     */
    <T> CompletableFuture<T> sendDeleteRequest(Request request,
                                               TypeReference<T> typeReference);
}
