package com.usha.java8practice;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class SuplierEx {
public static void main(String[] args) {
	Supplier<String> spr=()->"java program";
	System.out.println(spr.get());
	
	Consumer<String> cs=(msg)->System.out.println(msg);
	cs.accept("java");
}
}
