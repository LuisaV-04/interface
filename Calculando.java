package aula_interface;

public class Calculando implements Calculos{

	double a = 1, b = 5, somar, subtrair, mult;
	int c = 1, d = 5, div, exp;
			
	@Override
	public double somar() {
		return somar = a + b;
	}
	
	@Override
	public double subtrair() {
		return subtrair = a - b;
	}
	
	@Override
	public double mult() {
		return mult = a * b;
	}
	
	@Override
	public int div() {
		return div = c / d;
	}
	
	@Override
	public double exp() {
		return Math.pow(c, d);
	}
}