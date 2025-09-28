package edu.wgu.d387_sample_code.rest;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ExecutorService;

import static java.util.concurrent.Executors.newFixedThreadPool;

@CrossOrigin
@RestController
public class WelcomeController {
    static ExecutorService messageExecutor=newFixedThreadPool(4);

    @GetMapping("/welcome")
    public String[] welcomeMsg(){
        String[] messages = {"",""};
        messageExecutor.execute(() -> {
            messages[0] = WelcomeResource.getWelcomeResource("en_US");
        });
        messageExecutor.execute(() -> {
            messages[1] = WelcomeResource.getWelcomeResource("fr_CA");
        });
        return messages;
    }
}
