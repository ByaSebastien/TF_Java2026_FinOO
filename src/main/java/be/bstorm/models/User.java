package be.bstorm.models;

import be.bstorm.enums.RoleEnum;
import be.bstorm.enums.UserGender;

public class User extends BaseEntity<Long>{

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private UserGender gender;
    private RoleClass roleClass;
    private RoleEnum roleEnum;

    public User() {}

    public User(String firstName, String lastName, String email, String password, UserGender gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.gender = gender;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserGender getGender() {
        return gender;
    }

    public void setGender(UserGender gender) {
        this.gender = gender;
    }

    public RoleClass getRoleClass() {
        return roleClass;
    }

    public void setRoleClass(RoleClass roleClass) {
        this.roleClass = roleClass;
    }

    public RoleEnum getRoleEnum() {
        return roleEnum;
    }

    public void setRoleEnum(RoleEnum roleEnum) {
        this.roleEnum = roleEnum;
    }
}
