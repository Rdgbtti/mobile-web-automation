package com.web.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.mobile.automation.base.BasePage;
import io.qameta.allure.Step;

/**
 * G1HomePage - Page Object para página inicial do G1
 * Responsável pela validação da página inicial do G1
 *
 * @author Rdgbtti
 * @version 1.0
 */
public class G1HomePage extends BasePage {

    // ==================== LOCATORS ====================
    private final By g1Logo = By.xpath("//a[contains(@href, 'g1.globo.com') and contains(@class, 'logo')]");
    private final By mainContent = By.xpath("//main | //*[@id='main'] | //*[@role='main']");
    private final By g1Header = By.xpath("//header | //*[@role='banner']");

    // ==================== CONSTRUCTOR ====================
    public G1HomePage(WebDriver driver) {
        super(driver);
    }

    // ==================== VALIDATIONS ====================

    /**
     * Valida se estamos na página inicial do G1
     * @return boolean - true se página carregou, false caso contrário
     */
    @Step("Validando que estamos na página inicial do G1")
    public boolean isG1HomePageLoaded() {
        try {
            waitForElementToBeVisible(mainContent, 10);
            String url = driver.getCurrentUrl();
            boolean isG1Url = url.contains("g1.globo.com") && !url.contains("search");

            if (isG1Url) {
                logger.info("✓ Página inicial do G1 carregada com sucesso");
            } else {
                logger.warn("✗ URL não corresponde ao G1: " + url);
            }
            return isG1Url;
        } catch (Exception e) {
            logger.error("✗ Erro ao validar página G1: " + e.getMessage());
            return false;
        }
    }

    /**
     * Valida se a logo do G1 está visível
     * @return boolean - true se logo está visível
     */
    @Step("Validando logo do G1")
    public boolean isG1LogoVisible() {
        try {
            boolean visivel = isElementDisplayed(g1Logo);
            if (visivel) {
                logger.info("✓ Logo do G1 validada com sucesso");
            } else {
                logger.warn("✗ Logo do G1 não está visível");
            }
            return visivel;
        } catch (Exception e) {
            logger.warn("✗ Erro ao validar logo: " + e.getMessage());
            return false;
        }
    }

    /**
     * Valida se o header está presente
     * @return boolean - true se header presente
     */
    @Step("Validando header da página")
    public boolean isHeaderPresent() {
        try {
            boolean presente = isElementDisplayed(g1Header);
            if (presente) {
                logger.info("✓ Header do G1 presente");
            }
            return presente;
        } catch (Exception e) {
            logger.warn("✗ Header não encontrado: " + e.getMessage());
            return false;
        }
    }

    // ==================== GETTERS ====================

    /**
     * Obtém o título da página
     * @return String - título da página
     */
    @Step("Obtendo título da página")
    public String getPageTitle() {
        String title = driver.getTitle();
        logger.info("📄 Título da página: " + title);
        return title;
    }

    /**
     * Obtém a URL atual
     * @return String - URL atual
     */
    @Step("Obtendo URL atual")
    public String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        logger.info("📍 URL atual: " + url);
        return url;
    }

    /**
     * Obtém o domínio do G1
     * @return String - domínio extraído da URL
     */
    @Step("Extraindo domínio")
    public String extractDomain() {
        String url = getCurrentUrl();
        try {
            return url.split("/")[2];
        } catch (Exception e) {
            logger.error("✗ Erro ao extrair domínio: " + e.getMessage());
            return "";
        }
    }
}

