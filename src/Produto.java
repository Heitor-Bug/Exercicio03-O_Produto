// Heitor Afonso Vieira de Almeida
// 1261947346

public class Produto {
    public String nome;
    public double preco;
    public int quantidadeEstoque;

    public void vender(int quantidade) {
        quantidadeEstoque -= quantidade;
    }

    public void repor(int quantidade) {
        quantidadeEstoque += quantidade;
    }

    public double calcularValorTotal() {
        return preco * quantidadeEstoque;
    }

    public void exibirInformacoes() {
        System.out.println("Produto: " + nome + " | Preço: R$ " + preco + " | Estoque: " + quantidadeEstoque + " unidades");
    }
}
