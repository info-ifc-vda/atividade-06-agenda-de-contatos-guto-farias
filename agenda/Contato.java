import java.util.ArrayList;
import java.util.List;

public class Contato {
    private String nome;
    private List<Email> emails;
    private List<Telefone> telefones;

    public Contato(String nome) {
        this.nome = nome;
        this.emails = new ArrayList<>();
        this.telefones = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarEmail(Email email) {
        emails.add(email);
    }

    public void adicionarTelefone(Telefone telefone) {
        telefones.add(telefone);
    }

    public void removerEmail(Email email) {
        emails.remove(email);
    }

    public void removerTelefone(Telefone telefone) {
        telefones.remove(telefone);
    }

    public List<Email> getEmails() {
        return emails;
    }

    public List<Telefone> getTelefones() {
        return telefones;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Nome: ").append(nome).append("\n");
        sb.append("Emails:\n");
        for (Email email : emails) {
            sb.append(email).append("\n");
        }
        sb.append("Telefones:\n");
        for (Telefone telefone : telefones) {
            sb.append(telefone).append("\n");
        }
        return sb.toString();
    }
}
