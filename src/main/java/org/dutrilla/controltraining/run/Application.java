package org.dutrilla.controltraining.run;

import org.openxava.spring.OpenXavaApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Arranca Control Training: Spring Boot levanta Tomcat y OpenXava.
 *
 * <p>La base de datos es PostgreSQL (ver {@code application.properties}); el usuario y la
 * contraseña llegan por las variables de entorno SPRING_DATASOURCE_USERNAME y
 * SPRING_DATASOURCE_PASSWORD. Basada en la clase Application de la plantilla oficial de
 * OpenXava 8.0.2, sin la HSQLDB embebida.
 */
@SpringBootApplication
public class Application extends OpenXavaApplication {

    public static void main(String[] args) throws Exception {
        SpringApplication.run(Application.class, args);
    }
}
