package com.exampls.demo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "feedbacks")
public class Feedback {
    @Id
    public String id;
    public String name;
    public String email;
    public String message;

    // Required empty constructor
    public Feedback() {}

    // Optional: constructor with values (for easier saving)
    public Feedback(String name, String email, String message) {
        this.name = name;
        this.email = email;
        this.message = message;
    }
}
