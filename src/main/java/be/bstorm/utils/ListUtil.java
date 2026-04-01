package be.bstorm.utils;

import be.bstorm.interfaces.InterfaceFonctionnel;
import be.bstorm.models.Animal;
import be.bstorm.models.User;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ListUtil {


    public static List<Animal> filter(List<Animal> list, InterfaceFonctionnel predicate) {

        List<Animal> list2 = new ArrayList<>();

        for(Animal item : list){
            if(predicate.test(item)){
                list2.add(item);
            }
        }

        return list2;
    }
}
