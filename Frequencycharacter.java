package com.pratice;

public class Frequencycharacter {

	public static void main(String[] args) {
		String s="banana";
	
		for(int i=0;i<s.length();i++) {
			int count=0;
			boolean counted=false;
			for(int j=0;j<i;j++) {
				if(s.charAt(i)==s.charAt(j)) {
					
					counted=true;
				break;
					
				}
			}
			if(counted) {
				continue;
				
			}
			for(int j=0;j<=s.length()-1;j++) {
				if(s.charAt(i)==s.charAt(j)) {
					count++;
				}
				
			}
			System.out.println("The frequency of char:"+s.charAt(i) +  "is "+count);
			
		}
		
		
	}

}
