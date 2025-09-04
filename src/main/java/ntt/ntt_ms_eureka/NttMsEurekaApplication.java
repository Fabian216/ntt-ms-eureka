package ntt.ntt_ms_eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class NttMsEurekaApplication {

	public static void main(String[] args) {
		SpringApplication.run(NttMsEurekaApplication.class, args);
	}

}
