package com.usha.core.comparable.test;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;


public class Product1DataStoredIntoFileTest {

	public static void main(String[] args) {
		List<Product1> list= new ArrayList<>();
		list.add( new Product1(111, "Mobile", 8000.00f));
		list.add( new Product1(222, "Imac", 16000.00f));
		list.add( new Product1(333, "iPhone", 14000.00f));
		list.add( new Product1(444, "Nokia", 10000.00f));
		
		try(BufferedWriter bw= new BufferedWriter( new FileWriter("C:/Users/usha/Desktop/Java/file_DB/product1datastore.txt"))){
			
			for(Product1 p:list) {
			bw.write(p.toString());
			bw.write("\n".toString());
			}
			System.out.println("file writer writes the data into file directory Successfully.");
		}catch (IOException ioe) {
			System.err.println(ioe);
		}catch(Exception e) {
			System.err.println(e);
		}
		
		System.out.println("reading from the program ");
		try(BufferedReader br=new BufferedReader(new FileReader("C:/Users/usha/Desktop/Java/file_DB/product1datastore.txt"))){
		//	br.read()
			if(br.read()!=-1) {
				Stream<String>  strObj=br.lines();
				//String file_data=br.readLine();
				strObj.forEach( data -> System.out.println(data));
				
				
				//System.out.println(file_data);
				System.out.println("read the data from file successully.");
				
			}
		}catch(Exception e) {
			System.err.println(e);
			
		}

	}

}
