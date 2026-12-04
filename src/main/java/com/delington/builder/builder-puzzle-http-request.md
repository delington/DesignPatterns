# Puzzle: The HTTP Request

**Goal:** refactor the smelly code below. Don't name the pattern in the code, work out which one fits. This one comes from the *creational* family: it's about how objects are **created**, not how they talk to each other.

## The smelly code

```java
import java.util.HashMap;
import java.util.Map;

public class HttpRequest {
    private final String url;               // required
    private final String method;            // default "GET"
    private final Map<String, String> headers; // default empty
    private final String body;              // default null
    private final int timeoutSeconds;       // default 30
    private final boolean followRedirects;  // default true
    private final int retries;              // default 0

    public HttpRequest(String url) {
        this(url, "GET");
    }

    public HttpRequest(String url, String method) {
        this(url, method, new HashMap<>());
    }

    public HttpRequest(String url, String method, Map<String, String> headers) {
        this(url, method, headers, null);
    }

    public HttpRequest(String url, String method, Map<String, String> headers, String body) {
        this(url, method, headers, body, 30);
    }

    public HttpRequest(String url, String method, Map<String, String> headers, String body,
                       int timeoutSeconds) {
        this(url, method, headers, body, timeoutSeconds, true);
    }

    public HttpRequest(String url, String method, Map<String, String> headers, String body,
                       int timeoutSeconds, boolean followRedirects) {
        this(url, method, headers, body, timeoutSeconds, followRedirects, 0);
    }

    public HttpRequest(String url, String method, Map<String, String> headers, String body,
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
}
```

And this is how it gets used:

```java
Map<String, String> headers = new HashMap<>();
headers.put("Content-Type", "application/json");

HttpRequest request = new HttpRequest(
        "https://api.example.com/users", "POST", headers, "{\"name\":\"Ann\"}", 10, true, 3);
```

Quick: what does `10, true, 3` mean? What if you only want to change the retries and keep everything else default? And nothing stops someone from passing a negative timeout, a blank URL, or changing the `headers` map after the request was created.

## Your mission

1. Construction must be **readable**: every value is named at the call site, so nobody has to guess what `10, true, 3` means.
2. Only the `url` is required. Everything else has a **sensible default** (`GET`, no headers, no body, 30 seconds, follow redirects, 0 retries).
3. A finished `HttpRequest` must be **immutable**: no setters, and nobody can change it afterwards, not even through a map they passed in.
4. A request must **never exist in an invalid state**. These must fail with an `IllegalArgumentException` at creation time:
   - blank `url`
   - `timeoutSeconds <= 0`
   - `retries < 0`
   - a `body` combined with the `GET` method
5. The `HttpRequest` constructor must **not be public**, so the only way to get an instance is the new mechanism you build.
6. Headers are added **one at a time**, and insertion order is kept.

## Success criteria

Keep these names, because `main` has to compile as written: `HttpRequest.builder(url)` returns an `HttpRequest.Builder`, and the methods are `method`, `header`, `body`, `timeoutSeconds`, `followRedirects`, `retries` and `build`.

```java
HttpRequest simple = HttpRequest.builder("https://api.example.com/users").build();
System.out.println(simple);
// GET https://api.example.com/users timeout=30s redirects=true retries=0 headers={} body=none

HttpRequest post = HttpRequest.builder("https://api.example.com/users")
        .method("POST")
        .header("Content-Type", "application/json")
        .header("Authorization", "Bearer abc")
        .body("{\"name\":\"Ann\"}")
        .timeoutSeconds(10)
        .retries(3)
        .build();
System.out.println(post);
// POST https://api.example.com/users timeout=10s redirects=true retries=3 headers={Content-Type=application/json, Authorization=Bearer abc} body={"name":"Ann"}
```

Validation (each of these must throw `IllegalArgumentException`):

```java
HttpRequest.builder("   ").build();                              // blank url
HttpRequest.builder("https://x.com").timeoutSeconds(0).build();   // bad timeout
HttpRequest.builder("https://x.com").retries(-1).build();         // bad retries
HttpRequest.builder("https://x.com").body("data").build();        // GET with a body
```

Independence between built objects:

```java
HttpRequest.Builder b = HttpRequest.builder("https://x.com").header("A", "1");
HttpRequest first = b.build();

b.header("B", "2");
HttpRequest second = b.build();

System.out.println(first);   // ... headers={A=1} ...
System.out.println(second);  // ... headers={A=1, B=2} ...
```

## Bonus challenges

- **Copy and tweak:** add `toBuilder()` to `HttpRequest`, so you can write `post.toBuilder().method("PUT").build()` and get a modified copy without touching the original.
- **Preset configurations:** add a static helper such as `HttpRequest.jsonPost(url, body)` that returns a builder already configured with the `POST` method and the JSON header. Callers can still adjust it before calling `build()`.
- **Compile-time required fields (advanced):** here `url` is required through `builder(url)`. How would you design it if there were *two* required fields, and the compiler had to refuse a `build()` call when one is missing? Look up the "step builder" idea.
- **Compare with the library way:** after finishing by hand, look at what Lombok's `@Builder` generates, and think about what it saves you and what it doesn't (hint: the validation).

## Tips

- **Where does the `url` go?** It's required, so it belongs in `builder(url)`, not in an optional setter that someone can forget.
- **The constructor:** make it `private` and let it take the builder (or the builder's fields). The builder is a nested `static class` of `HttpRequest`, so it can call a private constructor.
- **Fluent methods:** each builder method sets one field and returns `this`, so calls can be chained.
- **Defaults:** set them as the initial values of the builder's fields, not in `if` checks later.
- **Where to validate:** in `build()`, not in the individual setters. Think about *why*: the rule "no body with GET" involves two fields, and the order in which the caller sets them is arbitrary.
- **Immutability:** `final` fields and no setters are not enough, because the `headers` map is itself mutable. Copy it when building, and don't hand out a modifiable view.
- **Order of headers:** `Map.copyOf` doesn't preserve insertion order. Look at `LinkedHashMap` and `Collections.unmodifiableMap`.
- **The independence test:** if `first` changes when you call `b.header("B", "2")`, the builder and the product are sharing the same map.
- **Thread safety:** a builder is usually *not* shared between threads. The product it creates is immutable, which is what makes it safe to share.

## Questions to answer in your solution

- Which pattern did you use, and why?
- Why not use a no-argument constructor plus setters (the JavaBean style)? What guarantees do you lose?
- Why is validation in `build()` better than validation in each setter?
- A builder uses fluent chaining, and so did the **Decorator** you used with the discount. Structurally both look like `a.b().c()`, so how do they differ in *intent*? (Think: what is being chained, and what does the final object look like?)
- When is a builder **overkill**? Name a case where a plain constructor is the better choice.
