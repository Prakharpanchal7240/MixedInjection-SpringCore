package springcore.SetterAndConstructorInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("com/configuration/application-context.xml");
        Project bean = context.getBean("project", Project.class);
        
        System.out.println(bean);
    }
}
