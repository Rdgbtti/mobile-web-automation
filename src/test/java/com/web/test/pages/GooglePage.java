package com.web.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.mobile.automation.base.BasePage;
import io.qameta.allure.Step;

/**
 * GooglePage - Page Object para Google Search
 * Responsável pela interação com a página de pesquisa do Google
 *
 * @author Rdgbtti
 * @version 1.0
 */
public class GooglePage extends BasePage {

    // ==================== LOCATORS ====================
    private final By searchBox = By.name("q");
    private final By searchButton = By.name("btnK");
    private final By resultLink = By.xpath("//a[contains(@href, 'g1.globo.com')]");

    // ==================== CONSTRUCTOR ====================
    public GooglePage(WebDriver driver) {
        super(driver);
    }

    // ==================== ACTIONS ====================

    /**
     * Navega para a página do Google
     * @return GooglePage - para encadeamento de métodos (fluent interface)
     */
    @Step("Navegando para Google")
    public GooglePage navigateToGoogle() {
        driver.get("https://www.google.com");
        waitForElementToBeVisible(searchBox);
        logger.info("✓ Google carregado com sucesso");
        return this;
    }

    /**
     * Realiza busca no Google por um termo específico
     * @param searchTerm - termo a ser pesquisado
     * @return GooglePage - para encadeamento
     */
    @Step("Pesquisando por: {searchTerm}")
    public GooglePage searchFor(String searchTerm) {
        logger.info("🔍 Pesquisando por: " + searchTerm);
        sendKeys(searchBox, searchTerm);
        click(searchButton);
        waitSeconds(2);
        logger.info("✓ Pesquisa realizada");
        return this;
    }

    /**
     * Valida se o link do G1 está presente nos resultados
     * @return boolean - true se link encontrado, false caso contrário
     */
    @Step("Encontrando link do G1 nos resultados")
    public boolean isG1LinkPresent() {
        try {
            waitForElementToBeVisible(resultLink, 10);
            boolean presente = isElementDisplayed(resultLink);
            logger.info("✓ Link do G1 encontrado nos resultados");
            return presente;
        } catch (Exception e) {
            logger.warn("✗ Link do G1 não encontrado: " + e.getMessage());
            return false;
        }
    }

    /**
     * Clica no link do G1 nos resultados de busca
     */
    @Step("Clicando no link do G1")
    public void clickG1Link() {
        logger.info("🔗 Clicando no link do G1");
        click(resultLink);
        waitSeconds(3);
        logger.info("✓ Link clicado, aguardando carregamento");
    }

    /**
     * Obtém a URL atual da página
     * @return String - URL atual
     */
    @Step("Obtendo URL atual")
    public String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        logger.info("📍 URL atual: " + url);
        return url;
    }

    /**
     * Valida título da página
     * @return String - título da página
     */
    @Step("Obtendo título da página")
    public String getPageTitle() {
        String title = driver.getTitle();
        logger.info("📄 Título: " + title);
        return title;
    }
}

