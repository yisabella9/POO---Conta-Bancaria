public class Main {
    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria("Maria", 1234, 500.0);

        conta.exibirInformacoes();

        conta.depositar(200);
        conta.sacar(150);

        conta.exibirInformacoes();
    }
}