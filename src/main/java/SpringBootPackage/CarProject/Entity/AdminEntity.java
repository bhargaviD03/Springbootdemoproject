package SpringBootPackage.CarProject.Entity;

import jakarta.persistence.*;


@Entity
@Table(name="admin")
public class AdminEntity {
  @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY) //identity for mysql &sql ,sequence for postgresql
    private int serialno;
    private String adminid;
    private String name ;
    private String age;
    @Column(name="role")
    private String role;
    @Column(nullable = false,name="password")
    private String password;


    public AdminEntity(int serialno, String adminid, String name, String age, String role, String password) {
        this.serialno = serialno;
        this.adminid = adminid;
        this.name = name;
        this.age = age;
        this.role = role;
        this.password = password;
    }

    public AdminEntity(String adminid, String name, String age, String role, String password) {

    }

    public int getSerialno() {
        return serialno;
    }

    public void setSerialno(int serialno) {
        this.serialno = serialno;
    }

    public String getAdminid() {
        return adminid;
    }

    public void setAdminid(String adminid) {
        this.adminid = adminid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
