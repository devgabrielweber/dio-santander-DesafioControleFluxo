package DesafioControleFluxo;

import java.util.Scanner;

public class Contador {
	public static void main(String[] args) {
		int parametroUm;
		int parametroDois;
		try (Scanner terminal = new Scanner(System.in)) {
			System.out.println("Digite o primeiro parâmetro");
			parametroUm = terminal.nextInt();
			System.out.println("Digite o segundo parâmetro");
			parametroDois = terminal.nextInt();
			terminal.close();
		} catch (Exception e) {
			throw e;
		}

		try {
			contar(parametroUm, parametroDois);
		
		}catch (ParametrosInvalidosException exception) {
			System.out.println(exception.getMessage());
		}
		
	}
	static void contar(int parametroUm, int parametroDois ) throws ParametrosInvalidosException {
		if (parametroUm > parametroDois) {
			throw new ParametrosInvalidosException("O segundo parâmetro deve ser maior que o primeiro.");
		}
		int contagem = parametroDois - parametroUm;

		for(int x = 1; x <= contagem; x++){
			System.out.println(x);
		}
	}
}