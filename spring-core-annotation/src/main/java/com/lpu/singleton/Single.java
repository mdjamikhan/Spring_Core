package com.lpu.singleton;


  class SingleTon{
	private static SingleTon singleTon;
	
 
	
	private SingleTon() {
		
	}
	
	public static SingleTon checker() {
		if(singleTon==null) {
			return singleTon=new SingleTon();
			
		}
		
		return singleTon;
	}
	
}

public class Single {
	
 
    
    public static void main(String[] args) {
    	
    	SingleTon s1= SingleTon.checker();
    	SingleTon s2= SingleTon.checker();
		
		System.out.println(s1==s2);
    	
	}
	
	

}
