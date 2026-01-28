package tests;

import baseTest.BaseLogin;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.RegisterPage;
import utils.Config;
import utils.TestDataReader;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegisterTest extends BaseLogin {

    @Test
    void devecadastrarNovoUsuarioComSucesso() {

        LoginPage loginPage = new LoginPage(driver);
        RegisterPage registerPage = new RegisterPage(driver);
        Config config = TestDataReader.get();

        loginPage.deveClicarConta();
        loginPage.clicarlinkcadastrese();

        registerPage.cadastrarUsuario(
                config.email,
                config.password,
                config.securityAnswer
        );

        assertTrue(registerPage.registroCompleto(),
                "Mensagem de sucesso não foi exibida"
                );




    }




}
