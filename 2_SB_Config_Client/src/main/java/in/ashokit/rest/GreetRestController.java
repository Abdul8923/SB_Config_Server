package in.ashokit.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope
public class GreetRestController {
    @Value("${msg1}")
    private String msg;

    @GetMapping("/greet")
    public String greet(){
        return msg;
    }
}
