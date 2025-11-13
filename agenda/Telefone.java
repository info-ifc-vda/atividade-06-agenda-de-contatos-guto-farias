public class Telefone {
    private String numero;
    private String rotulo; // Exemplo: "Casa", "Trabalho", "Celular", etc.

    public Telefone(String numero, String rotulo) {
        this.numero = numero;
        this.rotulo = rotulo;
    }

    public String getNumero() {
        return numero;
    }

    public String getRotulo() {
        return rotulo;
    }

    @Override
    public String toString() {
        return rotulo + ": " + numero;
    }
}
