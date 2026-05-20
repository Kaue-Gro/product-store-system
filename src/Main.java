import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Produto>  produtos = new ArrayList<>();
        produtos.add (new ProdutoFisico("Iphone 17", 5100.00, 300));
        produtos.add (new ProdutoDigital("Curso java", 69.00, "WWW.baixar.com.br"));

        for (Produto p : produtos){
            p.Entregar();
            p.Exibirpreco();
        }
    }
}
