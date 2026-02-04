package com.example.automation.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.fr.Et;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.example.automation.configuration.DriverFactory.driver;
import static com.example.automation.utils.Basetools.waitEnableElementAndClick;

public class AdminSteps {

    @And("je clique sur le bouton {string} pour ajouter un utilisateur")
    public void jeCliqueSurLeBoutonAddPourAjouterUnUtilisateur(String nameBoutton){
        clickOnButton(nameBoutton);
    }

    public void clickOnButton(String buttonName){
        WebElement eltButton = driver.findElement(By.xpath("//button[normalize-space() = \""+buttonName+"\"]"));
        eltButton.click();
    }

    @And("je renseigne les champs pour la création d'un utilisateur avec les informations suivantes")
    public void jeRenseigneLesChampsPourLaCréationDUnUtilisateurAvecLesInformationsSuivantes(DataTable dataTable) {
        dataTable.asMap().forEach((fieldName, fieldValue) -> {
            WebElement inputField = driver.findElement(By.xpath("//div[normalize-space() = \""+fieldName+"\"]//following-sibling::div//input"));
            // je demande au bot de faire 2 inputs clavier ctrl a et clear pour vider le champ et le renseigner
            //inputField.sendKeys(Keys.CONTROL+"A");
            //inputField.sendKeys(Keys.DELETE);
            // Version plus simple pour vider et écrire
            //inputField.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
            inputField.sendKeys(fieldValue);
        });
    }

    @And("je selectionne les valeurs suivantes dans les listes déroulantes")
    public void jeSelectionneLesValeursSuivantesDansLesListesDéroulantes(DataTable dataTable) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));

        dataTable.asMap().forEach((fieldName, fieldValue) -> {
            wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(By.className("oxd-form-loader")));
            // Cliquer sur la liste déroulante personnalisée pour l’ouvrir
            WebElement dropdown = driver.findElement(By.xpath("//div[normalize-space() = \""+fieldName+"\"]//following-sibling::div//*[contains(@class,\"select-text-input\")]"));
            dropdown.click();
            // Sélectionner l’option correspondant à la valeur
            WebElement option = driver.findElement(By.xpath("//div[normalize-space() = \""+fieldValue+"\"]"));
            option.click();
        });
    }

    @And("je selectionne le nom de l'employé {string}")
    public void jeSelectionneLeNomDeLemployee(String employeeName) {
        driver.findElement(By.xpath("//input[contains(@placeholder,\"Type for hints...\")]")).sendKeys(employeeName);
        WebElement employeeNameOption = driver.findElement(By.xpath("//div[@class = 'oxd-autocomplete-option' and normalize-space() = \""+employeeName+"\"]"));
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElements(employeeNameOption));
        employeeNameOption.click();
    }

    @And("je clique sur le bouton {string} pour sauvegarder l'utilisateur")
    public void jeCliqueSurLeBoutonPourSauvegarder(String nameButton){
        clickOnButton(nameButton);
    }
    @Et("je reviens sur la page Admin en cliquant sur l'onglet {string}")
    public void jeCliqueSurLOnglet(String onglet) {
        WebElement ongletElt = driver.findElement(By.xpath("//span[normalize-space() = \""+onglet+"\"]"));
        ongletElt.click();
        //waitAndClick(ongletElt);
    }

    /*@Then("{String} est bien dans la base")
    public void jeVerifieQuilEstDansLaBase(){}*/

    @Given("je recherche l'utilisateur {string}")
    public void jeRechercheLUtilisateur(String username) {
        WebElement searchInput = driver.findElement(
                By.xpath("//label[normalize-space()='Username']/../following-sibling::div//input")
        );
        searchInput.sendKeys(username);
        clickOnButton("Search");
    }


    @When("je clique sur l'utilisateur {string}")
    public void jeCliqueSurLUtilisateur(String userName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // explicit wait donc prio sur les 10 s sur cet element précis

        // gérer le temps de chargement
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("oxd-form-loader")));

        String xpathpinceau = "//div[@role='row' and contains(.,'" + userName + "')]//button[i[contains(@class,'bi-pencil-fill')]]";

        WebElement boutonEdit = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpathpinceau)));
        boutonEdit.click();
    }


    @And("je modifie les champs utilisateur avec les informations suivantes")
    public void jeModifieLesChampsUtilisateurAvecLesInformationsSuivantes(DataTable dataTable) {
        dataTable.asMap().forEach((fieldName, fieldValue) -> {
            WebElement inputField = driver.findElement(
                    By.xpath("//label[normalize-space()='" + fieldName + "']/../following-sibling::div//input")
            );
            //inputField.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
            waitEnableElementAndClick(driver, inputField);
            inputField.sendKeys(Keys.CONTROL + "a");
            inputField.sendKeys(Keys.DELETE);
            inputField.sendKeys(fieldValue);
        });
    }

    @And("je clique sur le bouton {string} pour sauvegarder l'utilisateur modifié")
    public void jeSauvegarde(String nameButton){
        clickOnButton(nameButton);
    }
}
