package com.zhukovskiy.lib.client;

import com.fasterxml.jackson.core.type.TypeReference;
import org.asynchttpclient.RequestBuilder;

import java.util.concurrent.CompletableFuture;

public interface HttpClient {

    <T> CompletableFuture<T> sendGetRequest(RequestBuilder requestBuilder,
                                            String path,
                                            TypeReference<T> typeReference);

    <T> CompletableFuture<T> sendPostRequest(RequestBuilder requestBuilder,
                                             String path,
                                             TypeReference<T> typeReference);

    <T> CompletableFuture<T> sendPutRequest(RequestBuilder requestBuilder,
                                            String path,
                                            TypeReference<T> typeReference);

    <T> CompletableFuture<T> sendPatchRequest(RequestBuilder requestBuilder,
                                              String path,
                                              TypeReference<T> typeReference);

    <T> CompletableFuture<T> sendDeleteRequest(RequestBuilder requestBuilder,
                                               String path,
                                               TypeReference<T> typeReference);
}
