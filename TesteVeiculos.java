public class TesteVeiculos {

    public static void movimentarVeiculo(Veiculo x) {
        x.mover();
    }

    public static void main(String[] args) {
        Veiculo carro = new Carro();
        Veiculo bicicleta = new Bicicleta();
        movimentarVeiculo(carro);
        movimentarVeiculo(bicicleta);
    }
}