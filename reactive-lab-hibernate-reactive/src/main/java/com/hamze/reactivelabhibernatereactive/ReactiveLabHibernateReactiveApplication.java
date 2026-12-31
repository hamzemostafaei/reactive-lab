package com.hamze.reactivelabhibernatereactive;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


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
