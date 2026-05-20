public class ProdutoFisico extends Produto{
    private double peso;

    public ProdutoFisico(String nome, double preco, double peso){
        super(nome, preco);
        this.peso = peso;

    }

    @Override
    public void Entregar() {
        System.out.println("o Produto: " + getNome() + " do peso: " + peso + " Sera entrege via correios");
    }

    @Override
    public void Exibirpreco() {
        System.out.println("O valor total sera de: " + getPreco());

    }
}
