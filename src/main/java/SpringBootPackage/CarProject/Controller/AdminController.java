package SpringBootPackage.CarProject.Controller;

import SpringBootPackage.CarProject.AdminService.AdminService;
import SpringBootPackage.CarProject.DTO.AdminDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")

public class AdminController {
    @Autowired
    private AdminService service;
    @PostMapping("/register")
    public String  registerLogic(@RequestBody AdminDto dto){
        return service.RegisterLogic(dto);
    }
}
