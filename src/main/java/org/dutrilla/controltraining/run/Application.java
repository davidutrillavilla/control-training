package org.dutrilla.controltraining.run;

import org.openxava.spring.OpenXavaApplication;
import org.openxava.util.DBServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Arranca Control Training: Tomcat embebido con la aplicación OpenXava.
 * <p>
 * Se ejecuta directamente desde el IDE (Run de esta clase) o con {@code mvn spring-boot:run}.
 * Basada en la clase {@code Application} de la plantilla oficial de OpenXava 8.0.2.
 */
@SpringBootApplication
public class Application extends OpenXavaApplication {

    public static void main(String[] args) throws Exception {
        // Base de datos HSQLDB embebida, solo para desarrollo local.
        // Para usar PostgreSQL: comentar esta línea y configurar src/main/resources/application.properties
        DBServer.start("control-training-db");
        SpringApplication.run(Application.class, args);
    }

}
