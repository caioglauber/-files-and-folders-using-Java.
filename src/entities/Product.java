
package entities;

public class Product{
    private String nome;
    private Double preco;
    private Integer quantidade;

    public Product() {
    }

    public Product(String nome, Double preco, Integer quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }
    
    public double total(){
        return preco * quantidade;
    }

    @Override
    public String toString() {
        return  nome + "," + preco + "," + quantidade;
    }
    
    

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    

    public Integer getQuantidade() {
        return quantidade;
    }

    
    
    
}
