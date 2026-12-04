package com.ai.langchain4j.Controller;


import com.ai.langchain4j.Service.JavaTechieAIAgent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai-support")
public class AISupportController {
    private JavaTechieAIAgent agent;

    public AISupportController(JavaTechieAIAgent agent) {
        this.agent = agent;
    }

    @GetMapping
    public String chat(@RequestParam String message) {
        return agent.chat(message);
    }
}
