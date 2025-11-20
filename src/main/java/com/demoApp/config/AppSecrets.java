package com.demoApp.config;
import java.io.FileNotFoundException;

import java.io.IOException;
import java.io.PrintStream;
import java.text.DateFormat;

import java.time.LocalTime;

import java.util.Date;
import  java.util.Locale;
import java.util.ResourceBundle;
public class AppSecrets {


	//set Locale
	public static Locale setLocale(String language , String country) {
		//Locale locale = new Locale(language , country);
		Locale locale =  Locale.of(language , country);
		return locale;
	}
	
	
	public static String getSecretData(String key, String language, String country) {
		ResourceBundle rb  = ResourceBundle.getBundle("appData", setLocale(language,country));
		return rb.getString(key);
		
	}
	
	static String getDateTime(int style) {
		
		LocalTime currentTime = LocalTime.now();
		
		Date date = new Date(); //This has current date and time
		DateFormat  dtf = DateFormat.getDateInstance(style, setLocale("en","US"));
		String dt = dtf.format(date);
		return currentTime + " " + dt;
		
	}
	
	

	
	
	public static String ERROR_LOG(String msg) throws IOException {
		
		
		PrintStream out = new PrintStream("C:\\Users\\Giriraj\\eclipse-workspace\\AuthApp\\src\\main\\java\\com\\demoApp\\logger\\log.txt"); 
		//The color code is called ANSI codes
	    String log =  "\u001B[31m" + getDateTime(0)+" TYPE : ERROR " +msg;
	    out.append(log);
	    return log;
	    
	}
	
	public static String SUCCESS_LOG(String msg) throws FileNotFoundException {
		PrintStream out = new PrintStream("C:\\Users\\Giriraj\\eclipse-workspace\\AuthApp\\src\\main\\java\\com\\demoApp\\logger\\log.txt");
		String log = "\u001B[32m" + getDateTime(0)+ "TYPE : SUCCESS" +msg;
		out.append(log);
		return log;
		
	}
	
	public static String INFO_LOG(String msg) throws FileNotFoundException {
		PrintStream out = new PrintStream("C:\\Users\\Giriraj\\eclipse-workspace\\AuthApp\\src\\main\\java\\com\\demoApp\\logger\\log.txt");
		String log = "\u001B[33m" + getDateTime(0)+ "TYPE : INFO" +msg;
		out.append(log);
		return log;
		
	}
	
	

	
	
	public static void main(String []args) throws IOException {
//		System.out.println(getDateTime(0));
//		System.out.println(getDateTime(1));
//		System.out.println(getDateTime(2));
//		System.out.println(getDateTime(3));
		
		System.out.println(ERROR_LOG("some error occured in the app"));
		
	}
}

