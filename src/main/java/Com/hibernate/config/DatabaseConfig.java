package Com.hibernate.config;

import Com.hibernate.entity.Student;
//import com.hibernate.entity.Student;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class DatabaseConfig {
    private static final SessionFactory SESSION_FACTORY= buildSessionFactory();

    private static SessionFactory buildSessionFactory(){
        Configuration configuration = new Configuration()
                .addAnnotatedClass(Student.class);

        ServiceRegistry serviceRegistry=new StandardServiceRegistryBuilder()
                .applySettings(configuration.getProperties())
                .build();

        return configuration.buildSessionFactory(serviceRegistry);

    }
    public static SessionFactory getSessionFactory(){
        return SESSION_FACTORY;
    }

}