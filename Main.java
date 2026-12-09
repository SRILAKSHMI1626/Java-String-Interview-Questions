package com.pratice;

public class Main {

	public static void main(String[] args) {
		String str="pragramming";
		StringBuilder sb=new StringBuilder();
		for(int i=0;i<str.length();i++) {
			boolean found=false;
			for(int j=0;j<i;j++) {
				if(str.charAt(i)==str.charAt(j)) {
					found=true;
					break;
				}
			}
			if(!found) {
				sb.append(str.charAt(i));
			}
			
		}
		System.out.println(sb);
	}

}
