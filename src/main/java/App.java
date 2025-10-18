import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.junit.Assert;


import static org.springframework.util.Assert.*;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);

        HelloWorld hwBean1 = (HelloWorld) applicationContext.getBean("helloworld");
        HelloWorld hwBean2 = (HelloWorld) applicationContext.getBean("helloworld");

        Cat cBean1 = applicationContext.getBean(Cat.class);
        Cat cBean2 = applicationContext.getBean(Cat.class);

        if (hwBean1.equals(hwBean2)) {
            System.out.println("Бины HelloWorld равны");
        } else System.out.println("Бины HelloWorld не равны");

        if (cBean1.equals(cBean2)) {
            System.out.println("Бины Cat равны");
        } else System.out.println("Бины Cat не равны");
    }
}