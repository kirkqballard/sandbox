package org.kqballard;

public enum MyEnum {

	X("X", "exactly");
	private String letter;
	private String word;
	
	private MyEnum(String letter, String word) {
		this.letter = letter;
		this.word = word;
	}
	public String letter() {return letter; }
	public String word() {return word; }
}
