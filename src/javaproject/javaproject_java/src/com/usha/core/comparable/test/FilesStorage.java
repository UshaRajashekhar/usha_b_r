package com.usha.core.comparable.test;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class FilesStorage {
	
	
	public static void main(String[] args) throws FileNotFoundException {
		FileOutputStream fs=new FileOutputStream("C:/Users/usha/Desktop/Java/file_DB/filestorage.word");
		try(fs){
			String str="java is  programming language. ";
			//byte b[]=str.getBytes();
			fs.write(str.getBytes());
			System.out.println("executed");
	}catch(Exception e) {
		
	}
	
	        
	         
		
		
		
	}

}
