public class Idade {
    int anoNascimento = 2005;
    int anoAtual = 2026;
    int idade = anoAtual - anoNascimento;

    public static void main(String[] args) {
        Idade pessoa = new Idade();
        System.out.println("Idade = " + pessoa.idade);
    }
}
