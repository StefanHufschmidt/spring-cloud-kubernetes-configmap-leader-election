package info.deckermail.springk8sleaderelection;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SpringK8sLeaderElectionApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringK8sLeaderElectionApplication.class, args);
    }

}
