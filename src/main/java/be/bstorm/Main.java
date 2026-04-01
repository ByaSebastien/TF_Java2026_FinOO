package be.bstorm;

import be.bstorm.enums.Dice;
import be.bstorm.enums.RoleEnum;
import be.bstorm.enums.UserGender;
import be.bstorm.interfaces.UserService;
import be.bstorm.interfaces.impls.AnimalServiceImpl;
import be.bstorm.interfaces.impls.BaseServiceImpl;
import be.bstorm.interfaces.impls.UserServiceImpl;
import be.bstorm.models.Animal;
import be.bstorm.models.RoleClass;
import be.bstorm.models.User;

import java.util.List;

import static be.bstorm.enums.Dice.*;

public class Main {
    static void main() {


        User user = new User();
        user.setGender(UserGender.MALE);

        UserGender gender =  UserGender.MALE;
        gender = UserGender.values()[0];


        for(var g : UserGender.values()) {
            System.out.println(g.ordinal());
        }

        RoleClass roleClass = new RoleClass();
        roleClass.setName("ADMIN");

        user.setRoleClass(roleClass);
        user.setRoleEnum(RoleEnum.ADMIN);

        System.out.println(Dice.D6.roll());
        System.out.println(Dice.D100.roll());

        D100.roll();

        UserServiceImpl userService = new UserServiceImpl();
        AnimalServiceImpl animalService = new AnimalServiceImpl();


        userService.add(user);
        animalService.add(new Animal());

        List<User> users = userService.getAll();


    }
}
