public class carro {
    // Atributos (o que o carro TEM)
 String modelo;
 String cor;
 int velocidadeAtual;
 // Método (o que o carro FAZ)
 void acelerar(int incremento) {
 velocidadeAtual += incremento;
 System.out.println("O " + modelo + " acelerou para " + velocidadeAtual + "km/h.");
 }
}

