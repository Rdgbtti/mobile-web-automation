package com.web.test.tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import com.mobile.automation.base.BaseTest;
import com.web.test.pages.GooglePage;
import com.web.test.pages.G1HomePage;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;

/**
 * GoogleG1NavigationTest - Teste de fluxo completo
 * Abre Google → Pesquisa "G1" → Vai para página inicial do G1
 *
 * @author Rdgbtti
 * @version 1.0
 */
@Feature("Web Navigation")
@Story("Google to G1 Flow")
public class GoogleG1NavigationTest extends BaseTest {

    private GooglePage googlePage;
    private G1HomePage g1HomePage;

    @Override
    public void setUp() {
        super.setUp();
        // Configurar para teste web
        setUpWeb("chrome");
    }

    /**
     * Teste: Fluxo completo Google → Pesquisa G1 → Página G1
     * Severity: BLOCKER (teste crítico)
     */
    @Test(description = "Testar navegação do Google para G1")
    @Severity(SeverityLevel.BLOCKER)
    public void testGoogleToG1Navigation() {
        // ==================== ARRANGE ====================
        googlePage = new GooglePage(driver);
        g1HomePage = new G1HomePage(driver);

        // ==================== ACT & ASSERT ====================

        // Step 1: Navegar para Google
        googlePage.navigateToGoogle();
        logger.info("✓ STEP 1: Navegado com sucesso para Google");
        Assert.assertNotNull(driver.getTitle(), "Título da página não deve ser nulo");

        // Step 2: Pesquisar por G1
        googlePage.searchFor("G1");
        logger.info("✓ STEP 2: Pesquisa por 'G1' realizada");
        String searchUrl = googlePage.getCurrentUrl();
        Assert.assertTrue(searchUrl.contains("google.com"), "Deve estar no Google");

        // Step 3: Validar que link do G1 está presente
        boolean g1LinkPresente = googlePage.isG1LinkPresent();
        Assert.assertTrue(
            g1LinkPresente,
            "❌ Link do G1 não foi encontrado nos resultados de busca"
        );
        logger.info("✓ STEP 3: Link do G1 encontrado nos resultados");

        // Step 4: Clicar no link do G1
        googlePage.clickG1Link();
        logger.info("✓ STEP 4: Clicado no link do G1");
        waitSeconds(2);

        // Step 5: Validar que chegamos na página do G1
        boolean g1Carregado = g1HomePage.isG1HomePageLoaded();
        Assert.assertTrue(
            g1Carregado,
            "❌ Página inicial do G1 não foi carregada"
        );
        logger.info("✓ STEP 5: Página inicial do G1 carregada com sucesso");

        // Step 6: Validar URL contém g1.globo.com
        String url = g1HomePage.getCurrentUrl();
        Assert.assertTrue(
            url.contains("g1.globo.com"),
            "❌ URL não contém g1.globo.com: " + url
        );
        logger.info("✓ STEP 6: URL confirmada - " + url);

        // Step 7: Validar título da página
        String title = g1HomePage.getPageTitle();
        Assert.assertNotNull(title, "Título não deve ser nulo");
        Assert.assertFalse(title.isEmpty(), "Título não deve estar vazio");
        logger.info("✓ STEP 7: Título validado - " + title);

        // Step 8: Validar domínio
        String dominio = g1HomePage.extractDomain();
        Assert.assertTrue(
            dominio.contains("g1.globo.com"),
            "❌ Domínio inválido: " + dominio
        );
        logger.info("✓ STEP 8: Domínio validado - " + dominio);

        logger.info("\n" + "=".repeat(80));
        logger.info("✅ TESTE COMPLETO: Google → Busca G1 → Página G1 - SUCESSO!");
        logger.info("=".repeat(80));
    }

    /**
     * Teste: Validar se logo do G1 é visível
     * Severity: NORMAL
     */
    @Test(description = "Testar validação da logo do G1")
    @Severity(SeverityLevel.NORMAL)
    public void testG1LogoVisibility() {
        // Arrange
        googlePage = new GooglePage(driver);
        g1HomePage = new G1HomePage(driver);

        // Act
        logger.info("\n📋 Teste: Validação da Logo do G1");
        logger.info("-".repeat(80));

        googlePage.navigateToGoogle();
        logger.info("✓ Step 1: Google carregado");

        googlePage.searchFor("G1");
        logger.info("✓ Step 2: Pesquisa realizada");

        Assert.assertTrue(googlePage.isG1LinkPresent(), "Link do G1 não encontrado");
        logger.info("✓ Step 3: Link do G1 encontrado");

        googlePage.clickG1Link();
        logger.info("✓ Step 4: Link clicado");

        // Assert
        boolean logoVisivel = g1HomePage.isG1LogoVisible();
        Assert.assertTrue(
            logoVisivel,
            "❌ Logo do G1 não está visível na página"
        );
        logger.info("✓ Step 5: Logo do G1 validada com sucesso");
        logger.info("-".repeat(80) + "\n");
    }

    /**
     * Teste: Carregamento direto da página G1
     * Severity: NORMAL
     */
    @Test(description = "Testar carregamento direto da página G1")
    @Severity(SeverityLevel.NORMAL)
    public void testG1DirectPageLoad() {
        // Arrange
        g1HomePage = new G1HomePage(driver);

        // Act
        logger.info("\n📋 Teste: Acesso Direto ao G1");
        logger.info("-".repeat(80));

        driver.get("https://www.g1.globo.com");
        logger.info("✓ Step 1: Navegando para https://www.g1.globo.com");

        waitSeconds(2);
        logger.info("✓ Step 2: Aguardando carregamento");

        // Assert
        boolean pagCarregada = g1HomePage.isG1HomePageLoaded();
        Assert.assertTrue(
            pagCarregada,
            "❌ Página do G1 não carregou corretamente"
        );
        logger.info("✓ Step 3: Página G1 carregada com sucesso");

        // Validar header
        boolean headerPresente = g1HomePage.isHeaderPresent();
        Assert.assertTrue(
            headerPresente,
            "❌ Header não encontrado"
        );
        logger.info("✓ Step 4: Header do G1 validado");

        String titulo = g1HomePage.getPageTitle();
        logger.info("✓ Step 5: Título da página - " + titulo);

        logger.info("-".repeat(80) + "\n");
    }

    /**
     * Teste: Validações múltiplas da página G1
     * Severity: NORMAL
     */
    @Test(description = "Teste de validações múltiplas do G1")
    @Severity(SeverityLevel.NORMAL)
    public void testG1MultipleValidations() {
        // Arrange
        g1HomePage = new G1HomePage(driver);

        // Act
        logger.info("\n📋 Teste: Validações Múltiplas do G1");
        logger.info("-".repeat(80));

        driver.get("https://www.g1.globo.com");
        waitSeconds(2);

        // Assert múltiplas validações
        logger.info("✓ Step 1: Validando carregamento da página...");
        Assert.assertTrue(g1HomePage.isG1HomePageLoaded());

        logger.info("✓ Step 2: Validando logo...");
        Assert.assertTrue(g1HomePage.isG1LogoVisible());

        logger.info("✓ Step 3: Validando header...");
        Assert.assertTrue(g1HomePage.isHeaderPresent());

        logger.info("✓ Step 4: Validando URL...");
        String url = g1HomePage.getCurrentUrl();
        Assert.assertTrue(url.contains("g1.globo.com"));

        logger.info("✓ Step 5: Validando título...");
        String titulo = g1HomePage.getPageTitle();
        Assert.assertFalse(titulo.isEmpty());

        logger.info("✓ Step 6: Validando domínio...");
        String dominio = g1HomePage.extractDomain();
        Assert.assertTrue(dominio.contains("g1.globo.com"));

        logger.info("-".repeat(80));
        logger.info("✅ TODAS AS VALIDAÇÕES DO G1 PASSARAM!");
        logger.info("-".repeat(80) + "\n");
    }
}

