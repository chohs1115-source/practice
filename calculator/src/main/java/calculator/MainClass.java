package calculator;

import org.springframework.context.support.GenericXmlApplicationContext;

public class MainClass {

	public static void main(String[] args) {
		
		GenericXmlApplicationContext ctx = 
				new GenericXmlApplicationContext("classpath:appCtx.xml");
		
		AddCal addCal = ctx.getBean("cAdd", AddCal.class);
		addCal.Add(20, 10);
		
		SubCal subCal = ctx.getBean("cSub", SubCal.class);
		subCal.Sub(20, 10);
		
		MulCal mulCal = ctx.getBean("cMul", MulCal.class);
		mulCal.Mul(20, 10);
		
		DivCal divCal = ctx.getBean("cDiv", DivCal.class);
		divCal.Div(20, 10);
		
		ctx.close();

	}

}
