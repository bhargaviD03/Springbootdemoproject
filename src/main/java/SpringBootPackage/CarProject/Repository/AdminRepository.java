package SpringBootPackage.CarProject.Repository;

import SpringBootPackage.CarProject.Entity.AdminEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.cdi.JpaRepositoryExtension;
import org.springframework.stereotype.Repository;

@Repository //query logics
public interface  AdminRepository extends JpaRepository<AdminEntity, Integer> {

}
