package com.pratice;

public class StringDemo {

	public static void main(String[] args) {
		String str="programming";
		int []freq=new int[26];
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			freq[ch-'a']++;
			if(freq[ch-'a']==2) {
				System.out.println(ch);
				break;
			}
		}

	}

}
