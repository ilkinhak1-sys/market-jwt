package az.market.market3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("az.market.market3.repository")
@EntityScan("az.market.market3.entity")
public class Market3Application {


    public static void main(String[] args) {
        SpringApplication.run(Market3Application.class, args);
    }

}
