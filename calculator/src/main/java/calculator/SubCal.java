package calculator;

public class SubCal implements ICalculator {

	@Override
	public int doOperation(int n1, int n2) {
		return n1 - n2;
	}

}
