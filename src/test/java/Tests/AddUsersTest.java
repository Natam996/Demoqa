package Tests;

import Base.BaseTest;
import Pages.ElementsPage;
import Pages.HomePage;
import Pages.RegistrationFormPage;
import Pages.WebTablesPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class AddUsersTest extends BaseTest {

    //Potrebno je testirati dodavanje 3 korisnika na Web Tables
//Krenete na https://demoqa.com/, klik na Elements, pa na Web Tables. Raditi sa anotacijama kroz POM

    String firstName = "Ana";
    String lastName = "Smith";
    String age = "28";
    String email = "anas@gmail.com";
    String salary = "20000";
    String department = "legal";

    @BeforeMethod
    public void pageSetUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.navigate().to("https://demoqa.com/");

        homePage = new HomePage(driver);
        elementsPage = new ElementsPage(driver);
        webTablesPage = new WebTablesPage(driver);
        registrationFormPage = new RegistrationFormPage(driver);

    }

    @Test
    public void addUsers() throws InterruptedException {
        Thread.sleep(3000);
        homePage.clickOnElementsButton();
        elementsPage.clickOnWebTablesButton();
        webTablesPage.clickOnAddButton();
        registrationFormPage.inputFirstNameField(firstName);
        registrationFormPage.inputLastName(lastName);
        registrationFormPage.inputEmail(email);
        registrationFormPage.inputAge(age);
        registrationFormPage.inputSalary(salary);
        registrationFormPage.inputDepartment(department);
        registrationFormPage.clickOnSubmitButton();

        //---------------------------
        //asertacija

        WebElement addedEmail = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[2]/div[1]/div[2]/table/tbody/tr[4]/td[4]"));
        Assert.assertTrue(addedEmail.isDisplayed());



    }
    @AfterMethod
    public void tearDown(){
        //driver.quit();
    }
}
