public class concessionaria {
 public static void main(String[] args) {
 // Criando o primeiro Objeto (instanciando a classe)
 carro meuCarro = new carro();
 meuCarro.modelo = "Fusca";
 meuCarro.cor = "Azul";
 meuCarro.velocidadeAtual = 0;
 // Criando um segundo Objeto independente
 carro carroVizinho = new carro();
 carroVizinho.modelo = "Civic";
 carroVizinho.cor = "Prata";
 // Usando os métodos
 meuCarro.acelerar(40); // Saída: O Fusca acelerou para 40 km/h.
 }
}
