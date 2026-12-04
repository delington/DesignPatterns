package com.delington.builder;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class HttpRequest {
    private final String url;               // required
    private final String method;            // default "GET"
    private final Map<String, String> headers; // default empty
    private final String body;              // default null
    private final int timeoutSeconds;       // default 30
    private final boolean followRedirects;  // default true
    private final int retries;              // default 0

    private HttpRequest(String url, String method, Map<String, String> headers, String body,
                       int timeoutSeconds, boolean followRedirects, int retries) {
        this.url = url;
        this.method = method;
        this.headers = headers;
        this.body = body;
        this.timeoutSeconds = timeoutSeconds;
        this.followRedirects = followRedirects;
        this.retries = retries;
    }

    // getters and toString omitted

    public static Builder builder(String url) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("url must not be blank");
        }
        return new Builder(url);
    }

    public static Builder jsonPost(String url, String body) {
        return builder(url).method("POST").body(body).header("Content-Type", "application/json");
    }

    public static class Builder {
        private final String url;              // required
        private String method = "GET";            // default "GET"
        private Map<String, String> headers = new LinkedHashMap<>(); // default empty
        private String body = null;              // default null
        private int timeoutSeconds = 30;       // default 30
        private boolean followRedirects = true;  // default true
        private int retries;

        private Builder(String url) {
            this.url = url;
        }

        public Builder method(String method) {
            this.method = method;
            return this;
        }

        public Builder header(String header, String value) {
            this.headers.put(header, value);
            return this;
        }

        public Builder body(String body) {
            this.body = body;
            return this;
        }

        public Builder timeoutSeconds(int timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }

        public Builder retries(int retries) {
            this.retries = retries;
            return this;
        }

        public Builder followRedirects(boolean followRedirects) {
            this.followRedirects = followRedirects;
            return this;
        }

        public Builder headers(Map<String, String> headers) {
            this.headers.putAll(headers);   // copies the entries into the builder's own map
            return this;
        }

        public HttpRequest build() {
            var copyOfHeaders = Collections.unmodifiableMap(new LinkedHashMap<>(headers));

            if (ifHasBody() && isMethodGet()) {
                throw new IllegalArgumentException("body must be blank when using GET method");
            }
            if (this.retries < 0) {
                throw new IllegalArgumentException("retries must be >= 0");
            }
            if (this.timeoutSeconds <= 0) {
                throw new IllegalArgumentException("timeoutSeconds cannot be zero or negative");
            }
            if (this.method == null) {
                throw new IllegalArgumentException("method must not be null");
            }

            return new HttpRequest(url, method, copyOfHeaders, body, timeoutSeconds, followRedirects, retries);
        }

        private boolean isMethodGet() {
            return this.method != null && this.method.equalsIgnoreCase("GET");
        }

        private boolean ifHasBody() {
            return this.body != null && !this.body.isBlank();
        }
    }

    public Builder toBuilder() {
        return new Builder(this.url)
                .method(this.method)
                .headers(this.headers)
                .body(this.body)
                .timeoutSeconds(this.timeoutSeconds)
                .followRedirects(this.followRedirects)
                .retries(this.retries);
    }

    @Override
    public String toString() {
        return "HttpRequest{" +
                "url='" + url + '\'' +
                ", method='" + method + '\'' +
                ", headers=" + headers +
                ", body='" + body + '\'' +
                ", timeoutSeconds=" + timeoutSeconds +
                ", followRedirects=" + followRedirects +
                ", retries=" + retries +
                '}';
    }
}
