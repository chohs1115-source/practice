package calculator;

public class AssemblerCal {
	
	AddCal addCal;
	SubCal subCal;
	MulCal mulCal;
	DivCal divCal;
	
	public AssemblerCal(AddCal addCal, SubCal subCal, MulCal mulCal, DivCal divCal) {
		this.addCal = addCal;
		this.subCal = subCal;
		this.mulCal = mulCal;
		this.divCal = divCal;
		
	}

}
