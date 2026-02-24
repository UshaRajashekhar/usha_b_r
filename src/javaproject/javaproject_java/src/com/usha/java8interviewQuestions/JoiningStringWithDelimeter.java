package com.usha.java8interviewQuestions;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class JoiningStringWithDelimeter {
	public static void main(String[] args) {
		List<String>  s=List.of("usha ","priya","rajashekhar");
	         String  result=	s.stream().collect(Collectors.joining("delimeter","prefix","suffix"));
	         System.out.println(result);
	}

}
