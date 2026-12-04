package com.delington.builder;

public class Main {
    public static void main(String[] args) {
        HttpRequest simple = HttpRequest.builder("https://api.example.com/users").build();
        System.out.println(simple);
// GET https://api.example.com/users timeout=30s redirects=true retries=0 headers={} body=none

        HttpRequest request = HttpRequest.builder("https://api.example.com/users")
                .method("POST")
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer abc")
                .body("{\"name\":\"Ann\"}")
                .timeoutSeconds(10)
                .retries(3)
                .build();
        System.out.println(request);
// POST https://api.example.com/users timeout=10s redirects=true retries=3 headers={Content-Type=application/json, Authorization=Bearer abc} body={"name":"Ann"}

        //Validation (each of these must throw IllegalArgumentException):
        expectFailure("blank url",    () -> HttpRequest.builder("   ").build());
        expectFailure("bad timeout",  () -> HttpRequest.builder("https://x.com").timeoutSeconds(0).build());
        expectFailure("bad retries",  () -> HttpRequest.builder("https://x.com").retries(-1).build());
        expectFailure("GET with body", () -> HttpRequest.builder("https://x.com").body("data").build());

        //Independence between built objects:
        HttpRequest.Builder b = HttpRequest.builder("https://x.com").header("A", "1");
        HttpRequest first = b.build();

        b.header("B", "2");
        HttpRequest second = b.build();

        System.out.println(first);   // ... headers={A=1} ...
        System.out.println(second);  // ... headers={A=1, B=2} ...

        //Bonus
        var copy = second.toBuilder().method("PUT").build();
        System.out.println(copy);

        var jsonPost = HttpRequest.jsonPost("https://x.com", "{\"name\":\"Ann\"}").build();
        System.out.println(jsonPost);
    }

    private static void expectFailure(String label, Runnable action) {
        try {
            action.run();
            System.out.println("FAIL, no exception: " + label);
        } catch (IllegalArgumentException e) {
            System.out.println("OK: " + label + " -> " + e.getMessage());
        }
    }
}
