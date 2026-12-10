public class Carro {
    String marca;
    String modelo;
    int ano;
    Double velocidade;
    boolean ligado;

    public void acelerar(){
        System.out.println("Acelerando...");
        velocidade += 10;
    }
    public void frear(){
        System.out.println("Freando...");
        velocidade -= 10;
    }

    public Carro(String marca, String modelo, int ano, Double velocidade, boolean ligado){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.velocidade = velocidade;
        this.ligado = ligado;
    }
    public Carro(){
        this.marca = "Sem marca";
        this.modelo = "Sem modelo";
        this.ano = 0;
        this.velocidade = 0.0;
        this.ligado = false;
    }

    public static void main (String[] args){
        Carro fusca = new Carro("Volkswagen", "Fusca", 1970, 0.0, false);
        fusca.ligado = true;
        fusca.acelerar();
        fusca.acelerar();
        fusca.acelerar();
        fusca.acelerar();
        fusca.acelerar();
        fusca.frear();
        fusca.frear();
        fusca.frear();
        fusca.frear();

        Carro Jetta = new Carro();
        Jetta.marca = "Volkswagen";
        Jetta.modelo = "Jetta";
        Jetta.ano = 2020;
        Jetta.velocidade = 10.0;
        Jetta.ligado = true;
        Jetta.acelerar();
        Jetta.acelerar();
        Jetta.acelerar();
        Jetta.frear();
        Jetta.frear();
        Jetta.frear();
        Jetta.frear();
         Jetta.acelerar();
        Jetta.acelerar();
        Jetta.acelerar();
         Jetta.acelerar();
        Jetta.acelerar();
        Jetta.acelerar();
         Jetta.acelerar();
        Jetta.acelerar();
        Jetta.acelerar();

        System.out.println("Velocidade do Fusca: " + fusca.velocidade);
        System.out.println("Velocidade do Jetta: " + Jetta.velocidade);
    }
    
}
