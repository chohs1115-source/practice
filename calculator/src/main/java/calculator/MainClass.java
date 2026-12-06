package calculator;

import org.springframework.context.support.GenericXmlApplicationContext;

public class MainClass {

	public static void main(String[] args) {
		
		GenericXmlApplicationContext ctx = 
				new GenericXmlApplicationContext("classpath:appCtx.xml");
		
		ICalculator add = ctx.getBean("cAdd", ICalculator.class);
		ICalculator sub = ctx.getBean("cSub", ICalculator.class);
		ICalculator mul = ctx.getBean("cMul", ICalculator.class);
		ICalculator div = ctx.getBean("cDiv", ICalculator.class);
		
		System.out.println("덧셈: " + add.doOperation(20, 10));
		System.out.println("뺄셈: " + sub.doOperation(20, 10));
		System.out.println("곱셈: " + mul.doOperation(20, 10));
		System.out.println("나눗셈: " + div.doOperation(20, 10));
		
		ctx.close();

	}

}
