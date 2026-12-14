package SpringBootPackage.CarProject.AdminService;

import SpringBootPackage.CarProject.DTO.AdminDto;
import SpringBootPackage.CarProject.Entity.AdminEntity;
import SpringBootPackage.CarProject.Repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;


@Service
public class adminService {
    @Autowired // for object creation
    private AdminRepository adminRepository;

    public  String Adminregisterlogic(AdminDto adminDto){
        AdminEntity savedata= new AdminEntity(adminDto.getAdminid(),adminDto.getName(),adminDto.getAge(),adminDto.getRole(),adminDto.getPassword());
        adminRepository.save(savedata);
        return "Data Stored Successfully";
    }
}
