package hook;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import toolBox.browserManager.DriverManager;
import toolBox.browserManager.DriverManagerfactory;
import toolBox.browserManager.DriverType;

public class Hook {
    private static WebDriver driver;
    private DriverManager driverManager;


    //metodo para chamar o navegador
    @Before
    public void driversetup() {
        //escolha o navegador (CHROME, FIREFOX)
        driverManager = DriverManagerfactory.getManager(DriverType.CHROME);
        driver = driverManager.getDriver();
        driver.get("https://demoqa.com/");
    }

    //metodo para fechar a pagina quando acabar o teste
    @After
    public void tearDown() {
        driverManager.quitDriver();
    }


    //metodo para retornar o driver e poder ser chamado em outras classes
    public static WebDriver getDriver() {
        return driver;
    }
}
