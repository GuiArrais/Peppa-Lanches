
package config;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import peppa.hamburgueria.HamburgueriaApplication;

@CucumberContextConfiguration
@SpringBootTest(classes = HamburgueriaApplication.class)
public class CucumberSpringConfiguration {
}
