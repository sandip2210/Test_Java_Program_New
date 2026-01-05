package com.test;


public class TestDemo {

	private static TestDemo instance;

	private TestDemo() {}

	public static synchronized TestDemo getInstence()
	{
		if(instance==null)
		{
			instance =new TestDemo();
		}
		return instance;
	}

	public static void main(String[] args) {

		//TestDemo t=new TestDemo();
		System.out.println(TestDemo.getInstence().hashCode());

		//TestDemo t1=new TestDemo();
		System.out.println(TestDemo.getInstence().hashCode());
	}
}
