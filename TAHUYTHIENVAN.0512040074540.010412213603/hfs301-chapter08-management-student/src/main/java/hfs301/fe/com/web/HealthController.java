package hfs301.fe.com.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HealthController {

    @GetMapping("/ping")
    @ResponseBody
    public String ping() {
        return "OK";
    }
}
