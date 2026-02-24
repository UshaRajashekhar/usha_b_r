package com.usha.javaeightfeatures;

import java.util.Optional;

public class OptionalClass {
private int age;
private String name;

	public OptionalClass(int age,String name) {
		this.age=age;
		this.name=name;
	}

	public int getAge() {
		return age;
	}

	public String getName() {
		return name;
	}

	public static void main(String[] args) {
		OptionalClass oc=new OptionalClass(22,"usha");
		Optional<OptionalClass>  opt= Optional.ofNullable(oc);
		System.out.println(opt);
		if(opt.isPresent()) {
			System.out.println("is present ");
		}else {
			System.out.println("not present");
		}
		
		OptionalClass opc=opt.get();
		System.out.println(opc.getAge() +"\t"+opc.getName());
		
		
		/*String s="usha";
		Optional<String> op= Optional.of(s);
		System.out.println(op.isPresent());
		System.out.println(op.get());
		System.out.println(op.isEmpty());
		*/
		
		
		
	}

}
