// Produto.java
public abstract class Produto {
protected String id;
protected String nome;
protected double precoBase;


public Produto(String id, String nome, double precoBase) {
this.id = id;
this.nome = nome;
this.precoBase = precoBase;
	}	


public abstract double calcularImposto();


public String exibirDetalhes() {
return "ID: " + id + ", Nome: " + nome + ", Preço Base: " + Estoque.formatarMoeda(precoBase);
	}
}