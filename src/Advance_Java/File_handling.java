package Advance_Java;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
//import java.io.*;
import java.util.Scanner;

public class File_handling {

	public static void main(String[] args) {
     
//Java project file (Hitesh_practice) Refrewsh karna run karne ke baad
		//Creating new file  
		// if we does not create txt file then also it will create own when we are writing or reading txt file
		File merafile= new File ("erafile.txt");
		//File merafile= new File ("C:\\Users\\Lenovo\\eclipse-workspace1\\Hitesh_practice\\src\\Advance_Java\\erafile.txt");
		try {
			merafile.createNewFile();
		} catch (IOException e) {
			System.out.println("Unable to create ");
			e.printStackTrace();
		}

		//Writing in a file
		try {
			FileWriter merafile1= new FileWriter("erafile.txt");
			merafile1.write("This is our written file \n Kaise ho");
			merafile1.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		//Reading the file
		File obj=new File("erafile.txt");
		try {
			Scanner sc=new Scanner (obj);
			while(sc.hasNextLine()) {
				String line=sc.nextLine();
				System.out.println(line);
			}
			sc.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

		//Deleting a file
		/*File h=new File("erafile.txt");
		if(h.delete()) {
			System.out.println("I have deleted: "+h.getName());
		}
		else {
			System.out.println("Some error occured");
		}*/
	}

}
