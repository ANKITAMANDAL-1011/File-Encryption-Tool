package com.exampls.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class FeedbackController {

    @Autowired
    private FeedbackRepository feedbackRepo;

    @PostMapping("/feedback")
    @ResponseBody
    public String saveFeedback(@RequestParam("name") String name,
                               @RequestParam("email") String email,
                               @RequestParam("message") String message) {
        try {
            Feedback feedback = new Feedback(name, email, message);
            feedbackRepo.save(feedback);

            return "<h3>✅ Feedback Submitted Successfully!</h3>"
                 + "<p>Thank you, <b>" + name + "</b>!</p>";
        } catch (Exception e) {
            return "<h3>❌ Something went wrong!</h3><p>" + e.getMessage() + "</p>";
        }
    }
}
