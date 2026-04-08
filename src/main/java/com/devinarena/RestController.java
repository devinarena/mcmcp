package com.devinarena;

import static spark.Spark.get;

public class RestController {
    int serverPort = 8000;

    public RestController() {
        get("/hello", (req, res) -> "Hello World");
    }
}
