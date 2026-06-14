import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ServiceDController {

    @GetMapping("/api/d")
    public String handleRequestD() throws InterruptedException {
        Thread.sleep(1000);
        return "Відповідь від Сервісу D (після 1 сек затримки)";
    }
}