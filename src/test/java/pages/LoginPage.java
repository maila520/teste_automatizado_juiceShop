package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import java.time.Duration;


public class LoginPage {

    private WebDriver driver;

    private By botaoAlerta = By.xpath("//button[contains(@class,'mat-warn')]");
    private By botaoConta = By.id("navbarAccount");
    private By botaoConectar = By.id("navbarLoginButton");
    private By Email = By.id("email");
    private By password = By.id("password");
    private By criarNovoUsuario = By.cssSelector(".primary-link:nth-child(1)");





    public LoginPage(WebDriver driver){
        this.driver = driver;
    }


    public void deveClicarConta(){
        driver.findElement(botaoAlerta).click();
        driver.findElement(botaoConta).click();
        driver.findElement(botaoConectar).click();

    }
    public void clicarlinkcadastrese() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.mdc-snackbar__label")));
        WebElement botao = wait.until(ExpectedConditions.visibilityOfElementLocated(criarNovoUsuario));
        Actions actions = new Actions(driver);
        while (!botao.isDisplayed()) {
            actions.sendKeys(Keys.PAGE_DOWN).perform();
        }
        wait.until(ExpectedConditions.elementToBeClickable(botao));
        botao.click();
    }






}
