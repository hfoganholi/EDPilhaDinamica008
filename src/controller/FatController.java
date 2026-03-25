package controller;

import br.edu.fateczl.pilhaint.Pilha;

public class FatController {

	public int fatorial(int valor) {
		Pilha p = new Pilha();
		int val = valor;
		int resultado = 1; // Resultado acumulará os resultados
		// Abraçamos o uso da pilha com o try-catch para o Java parar de chorar
        try {
            while (valor > 0) {
                p.push(valor);
                valor--;
            }
            
            while (!p.isEmpty()) {
                int valorTop = p.pop(); // Agora o Java permite usar o pop() em paz!
                resultado = resultado * valorTop;
            }
            
        } catch (Exception e) {
            // Se por algum milagre a pilha der erro, ele avisa no console
            System.err.println("Erro ao manipular a pilha: " + e.getMessage());
        }
		return resultado;
	}
}
