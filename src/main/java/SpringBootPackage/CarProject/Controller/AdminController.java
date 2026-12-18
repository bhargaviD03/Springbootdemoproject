package SpringBootPackage.CarProject.Controller;

import SpringBootPackage.CarProject.AdminService.AdminService;
import SpringBootPackage.CarProject.DTO.AdminDto;
import SpringBootPackage.CarProject.Entity.AdminEntity;
import org.hibernate.internal.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/admin")

public class AdminController {
    @Autowired
    private AdminService service;
    @PostMapping("/register")
    public String  registerLogic(@RequestBody AdminDto dto){

        return service.RegisterLogic(dto);
    }

    @GetMapping("/all")
    public List<AdminEntity> getAll(){
        return service.DisplayAll();
    }

    @GetMapping("/id/{id}")
    public Optional<AdminEntity> getById(@PathVariable String adminid){
        return service.getById(adminid);
    }
}
