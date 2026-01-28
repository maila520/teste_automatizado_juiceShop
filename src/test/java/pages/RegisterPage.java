package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By criacaoNovoEmail = By.id("emailControl");
    private By criacaoNovaSenha = By.id("passwordControl");
    private By confirmeSenha = By.id("repeatPasswordControl");

    // mat-select da pergunta de segurança
    private By perguntaSeguranca = By.xpath(
            "//mat-label[contains(text(),'Security Question')]/ancestor::mat-form-field//mat-select"
    );

    private By respostaSeguranca = By.id("securityAnswerControl");

    // botão Register
    private By botaoRegistrar = By.id("registerButton");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void cadastrarUsuario(String email, String senha, String respostaSegurancaTexto) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(criacaoNovoEmail))
                .sendKeys(email);

        driver.findElement(criacaoNovaSenha).sendKeys(senha);
        driver.findElement(confirmeSenha).sendKeys(senha);

        selecionarPerguntaSeguranca("Mother's maiden name?");

        driver.findElement(respostaSeguranca).sendKeys(respostaSegurancaTexto);

        driver.findElement(botaoRegistrar).click();
    }

    private void selecionarPerguntaSeguranca(String pergunta) {

        // abre o select
        wait.until(ExpectedConditions.elementToBeClickable(perguntaSeguranca))
                .click();

        // clica na opção correta
        wait.until(ExpectedConditions.elementToBeClickable(
                opcaoPerguntaSeguranca(pergunta)
        )).click();
    }

    private By opcaoPerguntaSeguranca(String textoPergunta) {
        return By.xpath(
                "//mat-option//span[contains(text(),\"" + textoPergunta + "\")]"
        );
    }

    public boolean registroCompleto() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By snackBar = By.cssSelector("simple-snack-bar");

        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(snackBar))
                .getText()
                .contains("Registration completed");
    }

}
