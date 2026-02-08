package com.dmdev;

import com.dmdev.converter.BirthdayConverter;
import com.dmdev.entity.Birthday;
import com.dmdev.entity.Role;
import com.dmdev.entity.User;
import com.vladmihalcea.hibernate.type.json.JsonBinaryType;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.model.naming.CamelCaseToUnderscoresNamingStrategy;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.util.Locale;

public class HibernateRunner {

    public static void main(String[] args) {

        Locale.setDefault(Locale.ENGLISH);

        Configuration configuration = new Configuration();
//        configuration.setPhysicalNamingStrategy(new CamelCaseToUnderscoresNamingStrategy()); // или @Column в Entity
//        configuration.addAnnotatedClass(User.class); // или в конфиге
        configuration.addAttributeConverter(new BirthdayConverter());
        configuration.registerTypeOverride(new JsonBinaryType());
        configuration.configure("hibernate.cfg.xml"); // путь до файла настроек

        try (SessionFactory sessionFactory = configuration.buildSessionFactory();
             Session session = sessionFactory.openSession()) {

            session.beginTransaction();

//            User user = User.builder()
//                    .username("ivan9@gmail.com")
//                    .firstname("Ivan")
//                    .lastname("Sidorov")
//                    .info("""
//                            {
//                            "name": "Ivan",
//                            "id": "32"
//                            }
//                            """)
//                    .birthDate(new Birthday(LocalDate.of(2000, 1, 19)))
//                    .role(Role.ADMIN)
//                    .build();

//            session.delete(user);
            User user1 = session.get(User.class, "ivan1@gmail.com");
//            User user2 = session.get(User.class, "ivan@gmail.com");

            user1.setLastname("Petrov");
            System.out.println(session.isDirty());
            session.flush();

//            session.evict(user1);
//            session.clear();
//            session.close();

            session.getTransaction().commit();
        }
    }
}
