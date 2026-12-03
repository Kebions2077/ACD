public class Produto {
    private final Descriçao desc;
    private final double preço;
    private int quantidadeEstoque;

    public Produto(Descriçao desc, double preço, int quantidadeEstoque) {
        this.desc = desc;
        this.preço = preço;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public Descriçao getDesc() {
        return desc;
    }

    public double getPreço() {
        return preço;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void reduzirEstoque(int quantidade) {
        if (quantidade > quantidadeEstoque) {
            throw new IllegalStateException("Estoque insuficiente para " + desc);
        }
        quantidadeEstoque -= quantidade;
    }
}