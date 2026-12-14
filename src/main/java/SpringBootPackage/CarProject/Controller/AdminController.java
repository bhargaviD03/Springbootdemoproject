package SpringBootPackage.CarProject.Controller;

import SpringBootPackage.CarProject.AdminService.adminService;
import SpringBootPackage.CarProject.DTO.AdminDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin // to connect frontend url to backend
@RequestMapping("/admin") //
public class AdminController {
    // request or response => GetMapping=select,PostMapping=insert,PutMapping=delete,update
    @GetMapping("/get") //
    public String message(){

        return "Hello World!";
    }
    @Autowired
    private adminService Adminservice;
    @PostMapping("/register")
    public String AdminRegister(@RequestBody AdminDto adminDto){
        return Adminservice.Adminregisterlogic(adminDto);
    }

}
