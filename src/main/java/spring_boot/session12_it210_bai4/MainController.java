package spring_boot.session12_it210_bai4;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hospital")
public class MainController {

    @GetMapping("/status")
    public String checkStatus() {
        return "He thong xet nghiem dang hoat dong";
    }

    @GetMapping("/info")
    public String getServiceInfo() {
        return "Thong tin he thong xet nghiem";
    }
}
