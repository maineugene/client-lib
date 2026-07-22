package com.zhukovskiy.lib.client;

import com.fasterxml.jackson.core.type.TypeReference;
import org.asynchttpclient.RequestBuilder;
import org.asynchttpclient.Request;

import java.io.Closeable;
import java.util.concurrent.CompletableFuture;

public interface HttpClient extends Closeable {

    <T> CompletableFuture<T> sendGetRequest(Request request,
                                            TypeReference<T> typeReference);

    <T> CompletableFuture<T> sendPostRequest(Request request,
                                             TypeReference<T> typeReference);

    <T> CompletableFuture<T> sendPutRequest(Request request,
                                            TypeReference<T> typeReference);

    <T> CompletableFuture<T> sendPatchRequest(Request request,
                                              TypeReference<T> typeReference);

    <T> CompletableFuture<T> sendDeleteRequest(Request request,
                                               TypeReference<T> typeReference);
}
