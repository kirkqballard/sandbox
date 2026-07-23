package org.kqballard;

public class Subtester extends Tester implements ITester {
	
	Integer id = 8;
	public static final String FOO = "bar";
	
	public Subtester(Integer id) {
		this.id = id;
	}
	public static String print() {
		return FOO;
	}
	@Override
	public void method1() {
		// TODO Auto-generated method stub
		
	}
	
	public int compareTo(Object obj) {
		Subtester i = (Subtester) obj;
		return this.id - i.id;
	}
	
	public String toString() {
		return "" + this.id;
	}
}
