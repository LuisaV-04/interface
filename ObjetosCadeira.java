package aula_interface;

public class ObjetosCadeira {

	public static void main(String[] args) {
		
		Cadeira objetoCadeira = new CadeiraPlastico();
		
		objetoCadeira.sentar();
		objetoCadeira.levantar();
		objetoCadeira.empilhar();
		objetoCadeira.abaixar();
		objetoCadeira.arrastar();
		objetoCadeira.puxar();
		
	}

}