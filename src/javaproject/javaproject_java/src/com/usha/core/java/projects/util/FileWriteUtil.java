package com.usha.core.java.projects.util;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.List;
import java.util.stream.Stream;

import com.usha.core.java.projects.UserDetails;
import com.usha.core.java.projects.constats.BankConstants;

public class FileWriteUtil {

	public static <T> void fileWriter(String fileName, List<T> list) {
		try (FileOutputStream fs = new FileOutputStream(fileName)) {
			for (T ud : list) {
				fs.write(ud.toString().getBytes());
			}
			System.out.println("successfull");

		} catch (Exception e) {
			System.err.println(e);
		}

	}

	public static <T> void fileReader(String fileName) {
		int i = 0;
		try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

			if ((i = br.read()) != -1) {
				// br.toString().getBytes();
				Stream<String> strObj = br.lines();
				strObj.forEach(line -> {
					System.out.println(line);
				});
			}

		} catch (Exception e) {

		}

	}

}
