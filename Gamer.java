package aula_interface;

public class Gamer implements Computador{
	
	@Override
	public void ligar() {
		System.out.println("O computador Gamer está ligando");
	}
	
	@Override
	public void reiniciar() {
		System.out.println("O computador Gamer está reiniando");
	}
	
	@Override
	public void desligar() {
		System.out.println("O computador Gamer está desligando");
	}
	
	@Override
	public void carregandoSistema() {
		System.out.println("O computador Gamer está carregando o sistema");
	}
}