//package org.cinehub.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.orm.jpa.JpaTransactionManager;
//import org.springframework.orm.jpa.LocalEntityManagerFactoryBean;
//import org.springframework.transaction.PlatformTransactionManager;
//import org.springframework.transaction.annotation.EnableTransactionManagement;
//
//import jakarta.persistence.EntityManagerFactory;
//
//@Configuration
//@ComponentScan(basePackages = "org.cinehub") // pour scanner tes services, DAO, etc.
//@EnableTransactionManagement // pour activer @Transactional
//public class AppConfig {
//
//    /**
//     * Configure la factory JPA à partir du persistence.xml
//     */
//    @Bean
//    public LocalEntityManagerFactoryBean entityManagerFactory() {
//        LocalEntityManagerFactoryBean factoryBean = new LocalEntityManagerFactoryBean();
//        factoryBean.setPersistenceUnitName("cinehubPU"); // même nom que dans persistence.xml
//        return factoryBean;
//    }
//
//    /**
//     * Configure le gestionnaire de transactions JPA
//     */
//    @Bean
//    public PlatformTransactionManager transactionManager(EntityManagerFactory emf) {
//        return new JpaTransactionManager(emf);
//    }
//}
