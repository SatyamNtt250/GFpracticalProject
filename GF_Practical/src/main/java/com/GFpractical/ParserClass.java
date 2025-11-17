package com.GFpractical;

import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.JSONObject;

public class ParserClass {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
				char data[]=new char[500];
				String json;
				FileReader fr = new FileReader("C:\\Users\\350622\\eclipse-workspace\\GF_Practical\\src\\main\\resources\\CustomerData.json");
				fr.read(data);
				
				json=String.valueOf(data);
				
				System.out.println(json);
				
				JSONObject obj = new JSONObject(json);
				
				String id = obj.getString("Cust_ID");
		        String name = obj.getString("Cust_Name");
		        String address = obj.getString("Cust_Address");
		        String info = obj.getString("Cust_Info");
		        
		        System.out.println(id + name + address + info);


	}

}
