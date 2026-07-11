package com.zhukovskiy.lib.api;

public interface AbstractClient {

    /**
     * @return name of remote service (ex. "user-service")
     */
    String getClientName();
}
