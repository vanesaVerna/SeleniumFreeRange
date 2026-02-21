package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class PaginaPrincipal extends BasePage {
    private String searchButton = "//*[@id=\"page_section_48252437\"]/div/section/div[2]";
    private String sectionLink = "//a[normalize-space()='%s' and @href]";
    private String elegirUnPlanButton = "//*[@id=\"page_section_89489824\"]//a[contains(.,'Elegir Plan')]";

    public PaginaPrincipal() {
        super(driver);
    }

    public void navigateToFreeRangeTesters() {
        navigateTo("https://www.freerangetesters.com");
    }
    
    public void clickOnSectionNavigationBar(String section) {
        String xpathSection = String.format(sectionLink, section);
        
        List<WebElement> elements = driver.findElements(By.xpath(xpathSection));
        if (elements.isEmpty()) {
        throw new RuntimeException("La sección '" + section + "' no existe. Falla intencional para reporte.");
        }
        elements.get(0).click();
    }

    public void clickOnElegirPlanButton() {
        clickElement(elegirUnPlanButton);
    }
    public String getElegirPlanButton() {
    return elegirUnPlanButton;
}

}
