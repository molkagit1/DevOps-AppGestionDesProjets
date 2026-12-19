package tn.esprit.backend;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Disabled("Test d'intégration : nécessite une base MySQL, désactivé dans le pipeline CI")
class BackendApplicationTests {

    @Test
    void contextLoads() {
    }

}
