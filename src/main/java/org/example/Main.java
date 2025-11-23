package org.example;

import java.util.Map;

public class Main {

    private static final Map<String, String> GREETINGS = Map.of(
            "hun", "Szia",
            "eng", "Hello",
            "hin", "Namaste"
    );

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Error: please provide a name!");
            return;
        }

        String name = args[0];
        String language = "hun"; // default
        if (args.length > 1) {
            language = args[1];
        }

        if (!GREETINGS.containsKey(language)) {
            System.out.println("Unknown language: " + language);
            return;
        }

        String greeting = GREETINGS.get(language);
        System.out.println(greeting + ", " + name + "!");
    }
}
