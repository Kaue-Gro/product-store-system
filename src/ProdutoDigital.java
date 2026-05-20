public class ProdutoDigital extends Produto {
    private String linkbaixar;

    public ProdutoDigital (String nome, double preco, String linkbaixar){
        super(nome, preco);
        this.linkbaixar = linkbaixar;
    }

    @Override
    public void Entregar() {
        System.out.println("Enviando o link para baixar: " + linkbaixar);
    }

    @Override
    public void Exibirpreco() {
        System.out.println("Produto: " + getNome() + " R$" + getPreco());

    }
}
