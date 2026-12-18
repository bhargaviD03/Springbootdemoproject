package SpringBootPackage.CarProject.Repository;

import SpringBootPackage.CarProject.Entity.AdminEntity;
import org.hibernate.internal.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface  AdminRepository extends JpaRepository<AdminEntity,Integer> {
  Optional<AdminEntity> getParticularById(String adminid);
}
