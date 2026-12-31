package com.hamze.reactivelabhibernatereactive;

import org.hibernate.reactive.mutiny.Mutiny;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

@SpringBootApplication
public class ReactiveLabHibernateReactiveApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReactiveLabHibernateReactiveApplication.class, args);
    }

    /*@Bean
    public Mutiny.SessionFactory sessionFactory() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("my-persistence-unit");
        return emf.unwrap(Mutiny.SessionFactory.class);
    }*/

}
