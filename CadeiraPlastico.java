package aula_interface;

public class CadeiraPlastico implements Cadeira{

	@Override
	public void sentar() {
		System.out.println("Estão sentando na cadeira");
	}
	
	@Override
	public void levantar() {
		System.out.println("Estão se levantando da cadeira");
	}
	
	@Override
	public void empilhar() {
		System.out.println("Estão empilhando as cadeiras");
	}
	
	@Override
	public void abaixar() {
		System.out.println("Estão abaixando a cadeira");
	}
	
	@Override
	public void arrastar() {
		System.out.println("Estão arrastando a cadeira");
	}
	
	@Override
	public void puxar() {
		System.out.println("Estão puxando a cadeira");
	}
}
