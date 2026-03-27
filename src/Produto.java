public class Produto {
    public int codigo;
    public String nome;
    public Double preco;

    public Produto(int codigo, String nome, Double preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "Produto: " + codigo + " - " + nome + " - R$ " + preco;
    }
}
