package org.cinehub;

import org.cinehub.dto.FilmDTO;
import org.cinehub.model.Category;
import org.cinehub.model.Director;
import org.cinehub.model.Film;
import org.cinehub.service.FilmService;
import org.cinehub.repository.DirectorRepository;
import org.cinehub.repository.CategoryRepository;

//import org.cinehub.config.DatabaseConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("cinehub-servlet.xml");
        System.out.println("Spring context started successfully!");
    }

}