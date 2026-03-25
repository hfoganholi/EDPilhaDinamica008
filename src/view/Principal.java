package view;

import javax.swing.JOptionPane;

import controller.FatController;

public class Principal {

	public static void main(String[] args) {
		FatController ctrl = new FatController();
		int valor;
		do {
			valor = Integer.parseInt(JOptionPane.showInputDialog("Escolha um valor entre 0 e 10: "));
			/*try {
	            // TENTA ler o que o usuário digitou
	            String entrada = JOptionPane.showInputDialog("Escolha um valor entre 0 e 10: ");
	            
	            // Se ele clicar em Cancelar, sai do programa elegantemente
	            if (entrada == null) {
	                System.exit(0); 
	            }
	            
	            valor = Integer.parseInt(entrada);
	            
	        } catch (NumberFormatException e) {
	            // SE DEU ERRO (digitou letras ou vazio), avisa e deixa o laço repetir
	            JOptionPane.showMessageDialog(null, "Por favor, digite apenas números inteiros válidos!");
	            valor = -1; // Mantém o valor inválido para o while rodar de novo
	        }*/
		} while (valor < 0 || valor > 10);
		long resultado = ctrl.fatorial(valor);
		JOptionPane.showMessageDialog(null, "O fatorial de " + valor + " é: " + resultado);
	}
}
