package com.example.enu;

//Top Level enum
enum Browser{
	MicrosoftEdge, GoogleChrome,Firefox 
}

public class MyEnum {
	public static void main(String[] Args) {
		System.out.println("Md Shahajada Imran");
		
		Browser enumBrowser=Browser.Firefox;
		System.out.println(enumBrowser);
		
		//Nested Enum
		enum Day{
			Saturday,Sunday,Mondy,Tuesday,Wednesday,Thursday,Friday
		}
		
		Day enumDay=Day.Saturday;
		System.out.println(enumDay);
		
		//Printing all values of the enumeration 
		Day[] myArray=Day.values();
		for (Day v: myArray) {
			System.out.println(v);
		}
		
		
		
	}

}
