package be.bstorm;

import be.bstorm.enums.Dice;
import be.bstorm.enums.RoleEnum;
import be.bstorm.enums.UserGender;
import be.bstorm.interfaces.InterfaceFonctionnel;
import be.bstorm.interfaces.UserService;
import be.bstorm.interfaces.impls.AnimalServiceImpl;
import be.bstorm.interfaces.impls.BaseServiceImpl;
import be.bstorm.interfaces.impls.UserServiceImpl;
import be.bstorm.models.Animal;
import be.bstorm.models.RoleClass;
import be.bstorm.models.User;
import be.bstorm.utils.ListUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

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
        animalService.add(new Animal("Roger"));

        List<User> users = userService.getAll();


        List<Animal> animals = List.of(
                new Animal("Pierre"),
                new Animal("Pol"),
                new Animal("Jacques")
        );

        animals.forEach(a -> System.out.println(a.getName()));

        System.out.println("_________________________________________________");

//        InterfaceFonctionnel i = new InterfaceFonctionnel() {
//            @Override
//            public boolean test(Animal animal) {
//                return animal.getName().contains("Roger");
//            }
//        };

        InterfaceFonctionnel predicate = a -> a.getName().contains("Jacques");

        ListUtil.filter(animals, predicate)
                .forEach(a -> System.out.println(a.getName()));

//        animals.stream().filter(a -> a.getName().contains("Jacques")).forEach(System.out::println);


    }
}
