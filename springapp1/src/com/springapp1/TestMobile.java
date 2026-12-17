package com.springapp1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestMobile {

	public static void main(String[] args) {
		
//		Mobile m=new Mobile();
//		m.setBrand("One puls");
//		m.setModel("9R");
//		m.setPrice(40000);
		
		ApplicationContext contect=new ClassPathXmlApplicationContext("beans.xml");
		
	  Mobile m=(Mobile)contect.getBean("m1");
		
		System.out.println(m.getBrand());
		System.out.println(m.getModel());
		System.out.println(m.getPrice());
		
		
//		ApplicationContext contect1 =new ClassPathXmlApplicationContext("beans.xml");
//		
//		
//       Mobile a=(Mobile)contect1.getBean("m2");
//		
//		System.out.println(a.getBrand());
//		System.out.println(a.getModel());
//		System.out.println(a.getPrice());

	}

}
