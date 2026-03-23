package designpattern.creational;

import java.util.Map;

public class SingletonCar {

    private static SingletonCar singletonCar;

    public int doorSize;
    public Map<String, String> details;

    private SingletonCar(int doorSize, Map<String, String> details) {
        this.doorSize = doorSize;
        this.details = details;
    }

    public static SingletonCar getInstance(int doorSize, Map<String, String> details) {
        if(singletonCar == null)
            singletonCar = new SingletonCar(doorSize, details);
        return singletonCar;
    }
}
