package com.universite.gestion.cucumber;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.fr.Alors;
import io.cucumber.java.fr.Quand;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Value;

public class UiSteps {

    @Value("${local.server.port}")
    private int port;

    private WebDriver driver;
    private WebDriverWait wait;

    @Before("@ui")
    public void ouvrirNavigateur() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @After("@ui")
    public void fermerNavigateur() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Quand("j'ouvre la page des étudiants")
    public void jOuvreLaPageDesEtudiants() {
        driver.get("http://localhost:" + port + "/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("formulaire")));
    }

    @Quand("je saisis {string} et {string} puis je clique sur Ajouter")
    public void jeSaisisEtJeClique(String nom, String email) {
        driver.findElement(By.id("nom")).sendKeys(nom);
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("ajouter")).click();
    }

    @Alors("la liste affichée contient {string}")
    public void laListeAfficheeContient(String attendu) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#liste li.etudiant")));
        boolean trouve = driver.findElements(By.cssSelector("#liste li.etudiant")).stream()
                .map(WebElement::getText)
                .anyMatch(texte -> texte.equals(attendu));
        assertTrue(trouve, "Élément non trouvé dans la liste : " + attendu);
    }

    @Alors("le message affiché est {string}")
    public void leMessageAfficheEst(String attendu) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("message"), attendu));
        assertEquals(attendu, driver.findElement(By.id("message")).getText());
    }
}
