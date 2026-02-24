package com.usha.javaeightfeatures;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.Date;

public class JavaDateandTime {
	public static void main(String[] args) {
		Date dt=new Date();
		System.out.println(dt.getYear());
		System.out.println(dt.getDate());
		//LocalDate ld=new LocalDate();
		System.out.println("Local Date:: "+LocalDate.now());
		System.out.println("Zoned date Time::"+ZonedDateTime.now());
		System.out.println("Loacal Date and Time ::"+LocalDateTime.now());
		System.out.println(LocalDate.now());
		System.out.println(Instant.now());


	}


}
