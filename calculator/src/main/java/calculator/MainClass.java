package calculator;

import org.springframework.context.support.GenericXmlApplicationContext;

public class MainClass {

	public static void main(String[] args) {
		
		GenericXmlApplicationContext ctx = 
				new GenericXmlApplicationContext("classpath:appCtx.xml");
		
		AddCal addCal = ctx.getBean("cAdd", AddCal.class);
		addCal.Add(20, 10);
		
		SubCal subCal = new SubCal();
		subCal.Sub(20, 10);
		
		MulCal mulCal = new MulCal();
		mulCal.Mul(20, 10);
		
		DivCal divCal = new DivCal();
		divCal.Div(20, 10);
		
		ctx.close();

	}

}
