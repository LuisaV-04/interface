package aula_interface;

public class Home implements Computador{
	
	@Override
	public void ligar() {
		System.out.println("O computador Home está ligando");
	}
	
	@Override
	public void reiniciar() {
		System.out.println("O computador Home está reiniando");
	}
	
	@Override
	public void desligar() {
		System.out.println("O computador Home está desligando");
	}
	
	@Override
	public void carregandoSistema() {
		System.out.println("O computador Home está carregando o sistema");
	}
}