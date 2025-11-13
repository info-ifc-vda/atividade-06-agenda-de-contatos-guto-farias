import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private List<Contato> contatos;

    public Agenda() {
        contatos = new ArrayList<>();
    }

    // Adicionar um contato
    public void adicionarContato(Contato contato) {
        contatos.add(contato);
    }

    // Remover um contato
    public void removerContato(Contato contato) {
        contatos.remove(contato);
    }

    // Listar todos os contatos
    public void listarContatos() {
        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato na agenda.");
        } else {
            for (Contato contato : contatos) {
                System.out.println(contato);
                System.out.println("---------------------------");
            }
        }
    }

    public Contato buscarContatoPorNome(String nome) {
        for (Contato contato : contatos) {
            if (contato.getNome().equalsIgnoreCase(nome)) {
                return contato;
            }
        }
        return null; // Caso não encontre o contato
    }
}
