package interactions;

import hook.Hook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.FormPage;


import java.io.File;
import java.time.Duration;

import static java.awt.SystemColor.control;
import static utils.Utils.aguardar;

public class FormInteractions extends FormPage {
    private WebDriver driver = Hook.getDriver();
    private WebDriverWait wait;
    private JavascriptExecutor js;

    public FormInteractions(){
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
    }

    public void acessandoFormulario(){
        //para maximizar a tela
        driver.manage().window().maximize();

        // Aguarda 2 segundos para você ver a página inicial
        aguardar(2000);

        //scroll para baixo até o elemento (mais devagar)
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", formulario);

        //aguarda 3 segundos após o scroll para você ver
        aguardar(3000);

        //para clicar no formulario
        formulario.click();

        //aguarda o elemento da nova página aparecer
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[@id=\"app\"]/div/div/div/div[1]/div/div")
        ));

        // Aguarda 5 segundos para você ver a nova página
        aguardar(5000);
    }

    public void clicarPraticeForm(){
        // Aguarda um pouco para a página carregar
        aguardar(3000);

        // Clica usando JavaScript
        js.executeScript("Array.from(document.querySelectorAll('span.text')).find(el => el.textContent === 'Practice Form').click();");

        // Refresh na página
        driver.navigate().refresh();

        // Aguarda após refresh
        aguardar(10000);
    }

    public void preencherDadosForm(){
        //scroll para baixo até o elemento (mais devagar)
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", inputName);
        aguardar(3000);
        inputName.sendKeys("Rita");
        aguardar(3000);
        inputSurname.sendKeys("Carvalho");
        aguardar(3000);
        inputEmail.sendKeys("rita@mail.com");
        aguardar(3000);
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", radioFemale);
        radioFemale.click();
        aguardar(3000);
        mobileNumber.sendKeys("11223344556");
        aguardar(3000);

        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", dateOfBirth);
        dateOfBirth.click();
        aguardar(1000);
        getDateOfBirthSelect.click();
        aguardar(3000);

        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", hobbies);
        hobbies.click();
        aguardar(3000);

        // UPLOAD DE ARQUIVO
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", uploadArchive);
        uploadArquivo();
        aguardar(3000);

        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", adress);
        adress.sendKeys("Rua das flores, 123");
        aguardar(3000);

        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", adress);
        buttonSubmit.click();
        aguardar(10000);


    }


    public void uploadArquivo(){
        try {
            // Scroll para o elemento de upload
            js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", uploadArchive);
            aguardar(2000);

            String caminhoArquivo = new File("src/test/resources/txt/arquivo.txt").getAbsolutePath();

            File arquivo = new File(caminhoArquivo);
            if (!arquivo.exists()) {
                System.out.println("Arquivo não encontrado: " + caminhoArquivo);
                // Cria o arquivo se não existir
                arquivo.getParentFile().mkdirs();
                arquivo.createNewFile();
                System.out.println("Arquivo criado: " + caminhoArquivo);
            }

            // Faz o upload do arquivo
            uploadArchive.sendKeys(caminhoArquivo);

            System.out.println("Arquivo enviado com sucesso: " + arquivo.getName());

        } catch (Exception e) {
            System.out.println("Erro ao fazer upload do arquivo: " + e.getMessage());
        }
    }
}