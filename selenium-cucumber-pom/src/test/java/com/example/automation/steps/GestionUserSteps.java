package com.example.automation.steps;

import com.example.automation.configuration.ConfigReader;
import com.example.automation.configuration.DriverFactory;
import com.example.automation.pages.HomePage;
import com.example.automation.pages.LoginPage;
import com.example.automation.utils.Basetools;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.Assert.assertTrue;

public class GestionUserSteps extends Basetools {

    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage(driver);
    HomePage homePage = new HomePage(driver);


    @Then("Il est redirigé vers le tableau de bord")
    public void checkHome() {
        assertTrue(homePage.isDisplayed());
    }


    @And("Il est redirégé vers la selection {string}")
    public void redirectionSectionAdmin(String champs) {
        assertTrue(homePage.isDisplayed());
    }

    @Given("je sélectionne l'utilisateur {string} pour modification")
    public void modificationUtilisateur(String menuName) {
        WebElement menu = driver.findElement(By.xpath("//span[text()='" + menuName + "']"));
        menu.click();

    }

    @And("je modifie le statut en {string}")
    public void modificationDuStatus(String status) {

    }

    @And("je sauvegarde les modifications")
    public void sauvgarderLesModifications() {

    }

    @Then("je vois un message de confirmation {string}")
    public void confirmationsDesModifications(String modif) {

    }


}
