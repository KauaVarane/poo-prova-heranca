public class Produto {

    private String nome;
    private double preco;

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public double getPreco(){
        return preco;
    }

    public void setPreco(double preco){
        this.preco = preco;
    }

    public Produto(String nome, double preco){
        this.nome = nome;
        this.preco = preco;
    }
    public Produto(){
        this.nome = "Sem nome";
        this.preco = 0.0;
    }

    public void exibir(){
        System.out.println("Nome: " + nome);
        System.out.println("Preço: " + preco);
    }

    public static void main(String[] args) {
        Produto produto1 = new Produto("Notebook", 3500.00);
        Produto produto2 = new Produto();
        produto1.setNome("Computador");
        produto1.setPreco(4000.00);

        produto1.exibir();
        produto2.exibir();
    }
}
