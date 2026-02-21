package pages;

public class PaginaCursos extends BasePage {
    private String introduccionTestingLink = "//h3[normalize-space()='Introducción al Testing de Software']/ancestor::a";

    public PaginaCursos() {
        super(driver);
    }

    public void clickIntroduccionTestingLink() {
        clickElement(introduccionTestingLink);
    }
}
