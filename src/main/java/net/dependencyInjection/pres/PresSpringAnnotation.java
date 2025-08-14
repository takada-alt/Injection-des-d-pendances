package net.dependencyInjection.pres;

import net.dependencyInjection.metier.IMetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class PresSpringAnnotation {
    public static void main(String[] args) {
        ApplicationContext context =
                new AnnotationConfigApplicationContext("net.dependencyInjection");
        IMetier metier = (IMetier)context.getBean(IMetier.class);
        System.out.println(metier.calculate());
    }
}
