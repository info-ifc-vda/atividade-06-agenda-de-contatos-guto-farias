public class Main {
    public static void main(String[] args) {
        Agenda agenda = new Agenda();

        // Criar um novo contato
        Contato contato1 = new Contato("João Silva");
        contato1.adicionarEmail(new Email("joao.silva@gmail.com", "Pessoal"));
        contato1.adicionarEmail(new Email("joao.silva@empresa.com", "Trabalho"));
        contato1.adicionarTelefone(new Telefone("1234-5678", "Casa"));
        contato1.adicionarTelefone(new Telefone("9876-5432", "Celular"));

        // Adicionar o contato à agenda
        agenda.adicionarContato(contato1);

        // Criar outro contato
        Contato contato2 = new Contato("Maria Oliveira");
        contato2.adicionarEmail(new Email("maria@outlook.com", "Pessoal"));
        contato2.adicionarTelefone(new Telefone("4321-8765", "Trabalho"));

        // Adicionar à agenda
        agenda.adicionarContato(contato2);

        // Listar todos os contatos
        System.out.println("Lista de Contatos:");
        agenda.listarContatos();

        // Buscar um contato
        System.out.println("Buscando João Silva...");
        Contato contatoBuscado = agenda.buscarContatoPorNome("João Silva");
        if (contatoBuscado != null) {
            System.out.println("Contato encontrado: " + contatoBuscado);
        } else {
            System.out.println("Contato não encontrado.");
        }

        // Remover um contato
        System.out.println("Removendo João Silva...");
        agenda.removerContato(contato1);

        // Listar novamente após remoção
        System.out.println("Lista de Contatos após remoção:");
        agenda.listarContatos();
    }
}
