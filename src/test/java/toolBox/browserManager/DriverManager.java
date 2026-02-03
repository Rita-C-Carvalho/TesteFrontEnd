package toolBox.browserManager;

import org.openqa.selenium.WebDriver;

public abstract class DriverManager {

    protected WebDriver driver;

    protected abstract void createDriver();

    //metodo para fechar a pagina
    public void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    //metodo para criar e retornar o driver
    public WebDriver getDriver() {
        if (driver == null) {
            createDriver();
        }
        return driver;
    }
}
