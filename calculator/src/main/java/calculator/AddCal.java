package calculator;

public class AddCal implements ICalculator {

	@Override
	public int doOperation(int n1, int n2) {
		return n1 + n2;
	}
	
}
