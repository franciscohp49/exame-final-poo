// Main.java
public class Main {
public static void main(String[] args) {
Produto p1 = new ProdutoFisico("P001", "Cadeira", 200.0, 5.5);
Produto p2 = new ProdutoDigital("D001", "Curso Java", 150.0, 850);


Estoque estoque = new Estoque();


estoque.definirProduto(p1.id);
estoque.adicionarEstoque(10);


estoque.definirProduto(p2.id);
estoque.adicionarEstoque(5);


Produto[] produtos = {p1, p2};
for (Produto p : produtos) {
System.out.println(p.exibirDetalhes());
System.out.println("Imposto: " + Estoque.formatarMoeda(p.calcularImposto()));
System.out.println();
}


estoque.definirProduto(p1.id);
System.out.println("Remoção bem-sucedida? " + estoque.removerEstoque(3));
System.out.println("Quantidade atual: " + estoque.getQuantidadeEmEstoque());


System.out.println("Tentativa inválida: " + estoque.removerEstoque(20));


System.out.println("Total de produtos cadastrados: " + Estoque.totalProdutosCadastrados);
}
}