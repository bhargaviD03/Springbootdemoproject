package SpringBootPackage.CarProject.AdminService;
import SpringBootPackage.CarProject.DTO.AdminDto;
import SpringBootPackage.CarProject.Entity.AdminEntity;
import SpringBootPackage.CarProject.Repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    public Optional<AdminEntity> getParticularById(String adminid){
        return Repository.findByAdminid(adminid);
    }

}
