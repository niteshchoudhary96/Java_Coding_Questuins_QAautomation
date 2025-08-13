package JAVA_Questions.JAVA_Questions;

public class Swap_TWO_Strings {

	public static void main(String[] args) {

		
		String name = "java";
		String surename = "coding";
	
		
		name =  name+surename;
		
		surename = (String) name.subSequence(0, name.length() - surename.length());
		
		System.out.println("surename :"+ surename);
		
		name = name.substring(surename.length());
		
		System.out.println("Name :"+name);
		
	}

}
