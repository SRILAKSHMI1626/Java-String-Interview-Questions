package com.pratice;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
		String s1="listen";
		String s2="slient";
		s1=s1.toLowerCase();
		s2=s2.toLowerCase();
		char[] ch1=s1.toCharArray(); //aaabbcccc
		char[] ch2=s2.toCharArray();
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		if(Arrays.equals(ch1,ch2)) {
			System.out.println("Both Strings are Anagram");
		}
		else {
			System.out.println("Both Strings are not Anagram");
		}
	}

}
