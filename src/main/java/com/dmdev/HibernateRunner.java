package com.dmdev;

import com.dmdev.entity.Birthday;
import com.dmdev.entity.Company;
import com.dmdev.entity.PersonalInfo;
import com.dmdev.entity.User;
import com.dmdev.util.HibernateUtil;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.util.Locale;

@Slf4j
public class HibernateRunner {

    public static void main(String[] args) {

        Locale.setDefault(Locale.ENGLISH);

        Company company = Company.builder()
                .name("Amazon")
                .build();

        User user = User.builder()
                .username("denis@gmail.com")
                .personalInfo(PersonalInfo.builder()
                        .lastname("Denis")
                        .firstname("Denisov")
                        .birthDate(new Birthday(LocalDate.of(2020, 1, 29)))
                        .build())
                .company(company)
                .build();

        try (SessionFactory sessionFactory = HibernateUtil.buildSessionFactory()) {
            Session session = sessionFactory.openSession();
            try (session) {
                Transaction transaction = session.beginTransaction();

                User user1 = session.get(User.class, 1L);
                session.evict(user1);

                session.getTransaction().commit();
            }
        }
    }
}
