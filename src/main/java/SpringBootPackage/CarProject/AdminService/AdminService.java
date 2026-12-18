package SpringBootPackage.CarProject.AdminService;
import SpringBootPackage.CarProject.DTO.AdminDto;
import SpringBootPackage.CarProject.Entity.AdminEntity;
import SpringBootPackage.CarProject.Repository.AdminRepository;
import org.hibernate.internal.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.PatchExchange;

import java.util.List;

@Service
public class AdminService {
    @Autowired
    private AdminRepository Repository;

    public  String RegisterLogic(AdminDto dto){
        AdminEntity register = new AdminEntity();
        register.setAdminid(dto.getAdminid());
        register.setName(dto.getName());
        register.setAge(dto.getAge());
        register.setRole(dto.getRole());
        register.setPassword(dto.getPassword());
        Repository.save(register);
        return "Registration Successful";
    }

    public List<AdminEntity> DisplayAll(){
        return Repository.findAll();
    }

    public Optional<AdminEntity> getById(String adminid){
        return Repository.getParticularById(adminid);
    }
}
