package SpringWork;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class FirstProjApplication
{
    public static void main(String args[]){

        ApplicationContext cont = new ClassPathXmlApplicationContext("Spring.xml");

        Alien obj1= (Alien) cont.getBean("alien");
        obj1.code();

        System.out.println(obj1.getAge());
    }
}
