package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FormPage {

   @FindBy(xpath = "//*[@id=\"app\"]/div/div/div[2]/div/div[2]/div/div[3]")
    public WebElement formulario;

    @FindBy(xpath = "//*[@id=\"app\"]/div/div/div/div[1]/div/div/div[2]/span/div")
    public WebElement forms;

    @FindBy(xpath = "//li[@id='item-0' and contains(@class, 'btn-light')]")
    public WebElement praticeForm;

    @FindBy(xpath = "//*[@id=\"firstName\"]")
    public WebElement inputName;

    @FindBy(xpath = "//*[@id=\"lastName\"]")
    public WebElement inputSurname;

    @FindBy(xpath = "//*[@id=\"userEmail\"]")
    public WebElement inputEmail;

    @FindBy(xpath = "//*[@id=\"genterWrapper\"]/div[2]/div[2]/label")
    public WebElement radioFemale;

    @FindBy(xpath = "//*[@id=\"userNumber\"]")
    public WebElement mobileNumber;

    @FindBy(xpath = "//*[@id=\"dateOfBirthInput\"]")
    public WebElement dateOfBirth;

    @FindBy(xpath = "//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div[2]/div[2]/div[1]/div[3]")
    public WebElement getDateOfBirthSelect;

    @FindBy(xpath = "//*[@id=\"hobbiesWrapper\"]/div[2]/div[1]/label")
    public WebElement hobbies;

    @FindBy(xpath = "//*[@id=\"currentAddress\"]")
    public WebElement adress;

    @FindBy(xpath = "//*[@id=\"uploadPicture\"]")
    public WebElement uploadArchive;

    @FindBy(xpath = "//*[@id=\"submit\"]")
    public WebElement buttonSubmit;


}
