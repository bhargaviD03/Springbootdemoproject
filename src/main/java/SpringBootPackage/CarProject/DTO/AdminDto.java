package SpringBootPackage.CarProject.DTO;

import jakarta.persistence.Column;

public class AdminDto {
    private int serialno;
    private String adminid;
    private String name ;
    private String age;
    private String role;
    private String password;

    public AdminDto() {

    }

    public AdminDto(int serialno, String adminid, String name, String age, String role, String password) {
        this.serialno = serialno;
        this.adminid = adminid;
        this.name = name;
        this.age = age;
        this.role = role;
        this.password = password;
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
