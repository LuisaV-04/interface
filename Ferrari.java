package aula_interface;

public class Ferrari implements Veiculo{
	
	@Override
	public void ligar() {
		System.out.println("A Ferrari está ligada");
	}
	
	@Override
	public void desligar() {
		System.out.println("A Ferrari está desligada");
	}
	
	@Override
	public void manobrar() {
		System.out.println("A Ferrari está manobrando");
	}
	
	@Override
	public void engatar() {
		System.out.println("A Ferrari está engatando");
	}
	
	@Override
	public void acelerar() {
		System.out.println("A Ferrari está acelerar");
	}
	
	@Override
	public void freiar() {
		System.out.println("A Ferrari está freando");
	}
}
