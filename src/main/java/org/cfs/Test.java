package org.cfs;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("Beans.xml");

        Car car1 = context.getBean(Car.class);
        Car car2 = context.getBean(Car.class);

        System.out.println("same car object ? " + (car1 == car2));

        PetrolEngine p1 = context.getBean(PetrolEngine.class);
        PetrolEngine p2 = context.getBean(PetrolEngine.class);

        System.out.println("same petrol engine object ? " + (p1 == p2));

        car1.drive();
    }
}
