# 🌐 Web Automation - Google to G1

> 🎯 **Projeto de automação web que testa o fluxo completo: Google → Pesquisa → G1**

Este é um projeto de testes de automação web que utiliza o framework **mobile-automation-framework** como dependência. Testa o fluxo completo de navegação do Google até a página inicial do G1.

---

## 📋 O que é testado?

```
1️⃣  Google Home
   ↓
2️⃣  Buscar "G1"
   ↓
3️⃣  Resultados com link G1
   ↓
4️⃣  Clique no link
   ↓
5️⃣  Página inicial do G1
```

---

## ⚙️ Pré-requisitos

- **Java 17+** - Instalado e configurado
- **Maven 3.8+** - Instalado e configurado
- **Chrome ou Firefox** - Instalado no sistema
- **mobile-automation-framework** - Instalado localmente (`mvn install` no framework)

### Verificar instalação:

```bash
java -version
mvn -version
```

---

## 🚀 Como começar (5 passos)

### 1️⃣ Instalar o Framework

```bash
# Navigate para a pasta do framework
cd ../mobile-automation-framework-java

# Instalar localmente
mvn clean install
```

### 2️⃣ Clonar/Baixar este projeto

```bash
cd mobile-web-automation-g1
```

### 3️⃣ Instalar dependências do projeto

```bash
mvn clean install
```

### 4️⃣ Executar os testes

```bash
mvn clean test
```

### 5️⃣ Visualizar relatório

```bash
mvn allure:serve
```

---

## 📁 Estrutura do Projeto

```
mobile-web-automation-g1/
│
├── src/
│   └── test/
│       ├── java/
│       │   ├── pages/
│       │   │   ├── GooglePage.java              ← Page Object Google
│       │   │   └── G1HomePage.java              ← Page Object G1
│       │   │
│       │   └── tests/
│       │       └── GoogleG1NavigationTest.java  ← Testes (4 casos)
│       │
│       └── resources/
│           ├── config.properties                ← Configurações
│           ├── testng.xml                       ← Suite de testes
│           ├── log4j2.xml                       ← Logging
│           └── .gitignore
│
├── pom.xml                                      ← Maven config
├── README.md                                    ← Este arquivo
└── .gitignore
```

---

## 🧪 Testes Inclusos (4 testes)

### 1. **testGoogleToG1Navigation** ⭐ BLOCKER
Teste principal que percorre o fluxo completo:
- ✅ Abre Google
- ✅ Realiza busca por "G1"
- ✅ Localiza link do G1 nos resultados
- ✅ Clica no link
- ✅ Valida carregamento da página G1
- ✅ Valida URL (g1.globo.com)
- ✅ Valida título e domínio

### 2. **testG1LogoVisibility** 
Valida se a logo do G1 está visível:
- ✅ Segue fluxo até G1
- ✅ Valida presença e visibilidade da logo

### 3. **testG1DirectPageLoad**
Testa acesso direto ao G1:
- ✅ Acessa https://www.g1.globo.com diretamente
- ✅ Valida carregamento
- ✅ Valida header e logo

### 4. **testG1MultipleValidations**
Testa múltiplas validações:
- ✅ Carregamento da página
- ✅ Visibilidade da logo
- ✅ Header presente
- ✅ URL válida
- ✅ Título não vazio
- ✅ Domínio correto

---

## 🔧 Configurações

### config.properties

```properties
# Browser a usar (chrome, firefox, edge, safari)
browser=chrome

# Modo sem interface gráfica
headless.mode=false

# Timeouts (segundos)
wait.timeout=15
implicit.wait=10

# Screenshots em falhas
screenshot.on.failure=true
```

### Alterar browser:

```bash
# Firefox
mvn clean test -Dbrowser=firefox

# Edge
mvn clean test -Dbrowser=edge
```

---

## 📊 Executar Testes Específicos

```bash
# Apenas teste principal
mvn clean test -Dtest=GoogleG1NavigationTest#testGoogleToG1Navigation

# Apenas testes de logo
mvn clean test -Dtest=GoogleG1NavigationTest#testG1LogoVisibility

# Com logs detalhados
mvn clean test -X

# Modo verbose
mvn clean test -e
```

---

## 📈 Relatórios

### Gerar e visualizar relatório Allure

```bash
mvn allure:report
mvn allure:serve
```

O relatório mostra:
- 📊 Gráficos de sucesso/falha
- 📝 Logs detalhados
- 📸 Screenshots (se houver falhas)
- ⏱️ Tempo de execução

### Limpar relatórios antigos

```bash
rm -rf allure-results allure-report
mvn clean test
```

---

## 🐛 Troubleshooting

### ❌ "WebDriver not found"

**Solução:**
```bash
# WebDriverManager baixa automaticamente
# Se ainda falhar, instale manualmente:
# Chrome: https://chromedriver.chromium.org
# Firefox: https://github.com/mozilla/geckodriver/releases
```

### ❌ "Element not found" / "Timeout"

**Soluções:**
1. Aumentar timeouts em `config.properties`
2. Verificar conexão internet (Google precisa estar acessível)
3. Verificar se o elemento existe na página

```properties
wait.timeout=30        # aumentar
explicit.wait=15       # aumentar
```

### ❌ "Página do G1 não carrega"

**Soluções:**
1. Verificar se G1 está acessível: `curl https://www.g1.globo.com`
2. Tentar com VPN se bloqueado geograficamente
3. Aumentar timeout inicial

### ❌ "Maven build fails"

**Soluções:**
```bash
# Limpar cache Maven
mvn clean

# Reininstalar dependências
mvn clean install -U

# Verificar Java version
java -version
```

---

## 📖 Exemplos de Uso

### Estender com novo teste

```java
@Test(description = "Novo teste personalizado")
public void testCustomFlow() {
    GooglePage google = new GooglePage(driver);
    G1HomePage g1 = new G1HomePage(driver);
    
    google.navigateToGoogle();
    google.searchFor("seu termo aqui");
    // ... seu código
}
```

### Usar as Pages em outro projeto

```java
// Simplesmente importar e usar
GooglePage googlePage = new GooglePage(driver);
googlePage.navigateToGoogle()
          .searchFor("termo")
          .clickG1Link();
```

---

## 📚 Documentação Framework

Para mais detalhes sobre o framework:
- 📖 `FRAMEWORK_GUIDE.md` - Guia de uso
- 🔗 `HYBRID_FRAMEWORK.md` - Features mobile/web
- 🌐 `API_REST_FRAMEWORK.md` - Testes API

---

## 🔗 Recursos Úteis

- [Selenium WebDriver Docs](https://www.selenium.dev/documentation/)
- [TestNG Documentation](https://testng.org/doc/)
- [Allure Report](https://docs.qameta.io/allure/)
- [Maven Documentation](https://maven.apache.org/guides/)

---

## 👤 Desenvolvido por

**Rdgbtti** - https://github.com/Rdgbtti

---

## 📄 Licença

Este projeto utiliza o framework `mobile-automation-framework` como dependência.

---

## 🎯 Roadmap

- [ ] Adicionar testes de performance
- [ ] Integração com JIRA (via framework)
- [ ] Testes em paralelo
- [ ] CI/CD Pipeline (GitHub Actions)
- [ ] Suporte a múltiplos browsers em paralelo

---

## 💡 Tips & Tricks

### Modo headless (sem interface)

```properties
headless.mode=true
```

### Aumentar verbosidade de logs

```properties
log.level=DEBUG
```

### Pegar screenshot manual

```java
ScreenshotUtil.takeScreenshot(driver, "meu-screenshot");
```

---

**Status**: ✅ Pronto para Produção

**Última atualização**: Maio 2026

