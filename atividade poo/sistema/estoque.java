package sistema;
import java.util.ArrayList;
public class estoque {
 // Lista dinâmica que guarda objetos do tipo Produto
 private ArrayList<produto> listaProdutos;
 public estoque() {
 this.listaProdutos = new ArrayList<>();
 }
 public void cadastrarProduto(produto novoProduto) {
 listaProdutos.add(novoProduto);
 System.out.println("Produto cadastrado com sucesso!");
 }
 public produto buscarPorCodigo(int codigo) {
 for (produto p : listaProdutos) { // Loop "for-each"
 if (p.getCodigo() == codigo) {
 return p;
 }
 }
 return null; // Retorna nulo se não encontrar
 }
 public void listarTodos() {
 if (listaProdutos.isEmpty()) {
 System.out.println("O estoque está vazio no momento.");
 return;
 }
 System.out.println("\n--- LISTA DE PRODUTOS EM ESTOQUE ---");
 for (produto p : listaProdutos) {
 System.out.println(p); // Chama automaticamente o toString()
 }
 }
}