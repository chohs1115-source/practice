package calculator;

public class MainClass {

	public static void main(String[] args) {
		
		AddCal addCal = new AddCal();
		addCal.Add(20, 10);
		
		SubCal subCal = new SubCal();
		subCal.Sub(20, 10);
		
		MulCal mulCal = new MulCal();
		mulCal.Mul(20, 10);
		
		DivCal divCal = new DivCal();
		divCal.Div(20, 10);

	}

}
