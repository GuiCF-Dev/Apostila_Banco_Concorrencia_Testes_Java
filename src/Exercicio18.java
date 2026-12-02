public class Exercicio18 {
    public static void main(String[] args) {
        validarPreco(12.50);
        System.out.println("Preço válido");
    }

    static void validarPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("Preço negativo");
        }
    }
}
