public class Eletronico extends Produto{
    int garantiaMeses;

    public Eletronico(String nome,double preco, int garantiaMeses){
        super ( nome,preco);
        this.garantiaMeses = garantiaMeses;
    }

    public Eletronico(){
        super();
        this.garantiaMeses = 0;
    }


    public static void main (String[] args ){
        Eletronico eletronico1 = new Eletronico ("Smartphone", 1500.00, 12);
        eletronico1.setNome("Tablet");
        eletronico1.setPreco(2000.00);
        eletronico1.exibir();
        System.out.println("-----------------------------------------------------");
        Eletronico eletronico2 = new Eletronico();
        eletronico2.setNome("Smartwatch");
        eletronico2.setPreco(800.00);
        eletronico2.exibir();
    }

}