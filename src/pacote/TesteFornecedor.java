package pacote;

public class TesteFornecedor {
    public static void main(String[] args) {
        Fornecedor f1 = new Fornecedor("Carlos", "Rua A, 123", "9999-8888", 5000, 1200);
        System.out.println("Nome: " + f1.getNome());
        System.out.println("Endereço: " + f1.getEndereco());
        System.out.println("Telefone: " + f1.getTelefone());
        System.out.println("Saldo: " + f1.obterSaldo());
    }
}
