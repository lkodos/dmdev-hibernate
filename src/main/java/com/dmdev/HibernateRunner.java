package com.dmdev;

import com.dmdev.entity.Birthday;
import com.dmdev.entity.PersonalInfo;
import com.dmdev.entity.User;
import com.dmdev.util.HibernateUtil;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.Locale;

@Slf4j
public class HibernateRunner {

//    private static final Logger log = LoggerFactory.getLogger(HibernateRunner.class);

    public static void main(String[] args) {

        Locale.setDefault(Locale.ENGLISH);

        User user = User.builder()
                .username("marat@gmail.com")
                .personalInfo(PersonalInfo.builder()
                        .lastname("Marat")
                        .firstname("Maratov")
                        .birthDate(new Birthday(LocalDate.of(2000, 1, 2)))
                        .build())
                .build();

        log.info("User entity is in transient state, object: {}", user);

        try (SessionFactory sessionFactory = HibernateUtil.buildSessionFactory()) {
            Session session1 = sessionFactory.openSession();
            try (session1) {
                Transaction transaction = session1.beginTransaction();
                log.trace("Transaction is created, {}" ,  transaction);

                session1.saveOrUpdate(user);
                log.trace("User is in persistent state: {}, session: {}" , user,  session1);

                session1.getTransaction().commit();
            }
            log.warn("User is in detached state: {}, session is closed: {}" , user,  session1);
            try (Session session = sessionFactory.openSession()) {
                PersonalInfo key = PersonalInfo.builder()
                        .lastname("Marat")
                        .firstname("Maratov")
                        .birthDate(new Birthday(LocalDate.of(2000, 1, 2)))
                        .build();

                User user2 = session.get(User.class, key);
                System.out.println();
            }
        } catch (Exception e) {
            log.error("Exception occured", e);
            throw e;
        }
    }
}
