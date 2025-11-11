package net.serghini.tpchercheurs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class TpChercheursApplication {

    public static void main(String[] args) {
        SpringApplication.run(TpChercheursApplication.class, args);
    }

}
