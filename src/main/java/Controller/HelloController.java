package Controller;

import org.springframework.boot.SpringBootVersion;
import org.springframework.web.bind.annotation.GetMapping;

public class HelloController {
    @GetMapping("/Hello")
    public String hello(){
        String bootVersion = SpringBootVersion.getVersion();
        String javaVersion = System.getProperty("java.version");
        return "Spring Boot" + bootVersion + ("/java" + javaVersion);
    }
}
