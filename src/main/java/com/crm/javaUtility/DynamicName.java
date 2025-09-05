package com.crm.javaUtility;

import java.util.Random;

public class DynamicName {
public static String generateName(int n, String name ) {
	Random r=new Random();
	int num = r.nextInt(n);
	return name+num;
}
}
