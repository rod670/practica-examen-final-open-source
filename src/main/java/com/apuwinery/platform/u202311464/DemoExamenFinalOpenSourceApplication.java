package com.apuwinery.platform.u202311464;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class DemoExamenFinalOpenSourceApplication {

    public static void main(String[] args) {

        SpringApplication.run(DemoExamenFinalOpenSourceApplication.class, args);
    }

}
