// Estoque.java
import java.util.HashMap;
import java.util.Map;


public class Estoque implements Estocavel {
private Map<String, Integer> mapaProdutos;
public static int totalProdutosCadastrados = 0;
private String produtoAtualId;


public Estoque() {
mapaProdutos = new HashMap<>();
}


public void definirProduto(String produtoId) {
this.produtoAtualId = produtoId;
if (!mapaProdutos.containsKey(produtoId)) {
mapaProdutos.put(produtoId, 0);
totalProdutosCadastrados++;
}
}


@Override
public void adicionarEstoque(int quantidade) {
mapaProdutos.put(produtoAtualId, mapaProdutos.get(produtoAtualId) + quantidade);
}


@Override
public boolean removerEstoque(int quantidade) {
int atual = mapaProdutos.get(produtoAtualId);
if (quantidade <= atual) {
mapaProdutos.put(produtoAtualId, atual - quantidade);
return true;
}
return false;
}


@Override
public int getQuantidadeEmEstoque() {
return mapaProdutos.get(produtoAtualId);
}


public static String formatarMoeda(double valor) {
return String.format("R$ %.2f", valor);
}
}