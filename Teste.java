class Veiculo {
    public Veiculo() {
        System.out.println("Veiculo");
    }
}

class Carro extends Veiculo {
    public Carro() {
        
        System.out.println("Carro");
    }
}

class Esportivo extends Carro {
    public Esportivo() {
        super();
        System.out.println("Esportivo");
    }
}

public class Teste {
    public static void main(String[] args) {
        Esportivo esportivo = new Esportivo();
        Carro carro = new Carro();
    }
}