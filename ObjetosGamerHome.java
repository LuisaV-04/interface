package aula_interface;

public class ObjetosGamerHome {

	public static void main(String[] args) {
		Gamer objetoGamer = new Gamer();
		Home objetoHome = new Home();
		
		objetoGamer.ligar();
		objetoGamer.reiniciar();
		objetoGamer.desligar();
		objetoGamer.carregandoSistema();
		
		objetoHome.ligar();
		objetoHome.reiniciar();
		objetoHome.desligar();
		objetoHome.carregandoSistema();
		
	}

}
