package com.intensedeep.intenseexplore.config;

import com.intensedeep.intenseexplore.model.Worker;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class HibernateConfig {

    @Autowired
    private Environment environment;

    @Bean
    @Primary
    public SessionFactory sessionFactory() {
        Configuration configuration = new Configuration();
        //configuration.configure();
        // Instead of configuration.configure()
        configuration.setProperty("hibernate.connection.driver_class", environment.getProperty("spring.datasource.driver-class-name"));
        configuration.setProperty("hibernate.connection.url", environment.getProperty("spring.datasource.url"));
        configuration.setProperty("hibernate.connection.username", environment.getProperty("spring.datasource.username"));
        configuration.setProperty("hibernate.connection.password", environment.getProperty("spring.datasource.password"));
        configuration.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
        configuration.setProperty("hibernate.hbm2ddl.auto", "create");
        configuration.setProperty("hibernate.show_sql", "true");

        configuration.addAnnotatedClass(Worker.class);

        ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                .applySettings(configuration.getProperties()).build();

        return configuration.buildSessionFactory();
    }
}
