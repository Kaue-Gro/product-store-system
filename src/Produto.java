public abstract class Produto {
    private double preco;
    private String nome;

    public Produto (String nome, double preco){
        this.nome = nome;
        this.preco = preco;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }
    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public abstract void  Entregar ();
    public abstract void Exibirpreco();
}
