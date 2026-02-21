package pages;

public class PaginaFundamentosTesting extends BasePage {
    private String texto = "Fundamentos y Principios Clave del Testing de Software";

    public PaginaFundamentosTesting() {
        super(driver);
    }

    public void visualizarTexto() {
        System.out.println(texto);
    }
}
