package wizzy.com.example.sabackend.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController  // cette classe est ex posable a un client
@RequestMapping(path = "test")
public class TestController {
    @GetMapping(path = "string")
    public String getString(){
        return "Chaine de caractere transmise par SA";
    }
}
