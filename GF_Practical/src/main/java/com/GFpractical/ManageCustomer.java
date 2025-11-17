package com.GFpractical;

import java.io.FileNotFoundException;
import java.io.FileReader;

import java.sql.*;
import org.json.JSONObject;

public class ManageCustomer {
	
	public String getCustomerFromJSON() throws Exception{
		
		
		char data[]=new char[500];
		String json;
		FileReader fr = new FileReader("C:\\Users\\350622\\eclipse-workspace\\GF_Practical\\src\\main\\resources\\CustomerData.json");
		fr.read(data);
		
		json=String.valueOf(data);
		
		System.out.println(json);
		System.out.println();
		
		return json;
		
		
		
		
	}
	
	public void getCustomer() {
		try{
			//load Postgres driver
			Class.forName("org.postgresql.Driver");
			System.out.println("driver loaded");
			
			//create Postgres DB connection
			Connection c = DriverManager.getConnection("jdbc:postgresql://localhost:5432/CustomerDB", "postgres", "postgres");
			System.out.println("connection done");
			
			//create statement
			Statement stmt = c.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM public.\"CustomerInformation\"");
			
			while (rs.next()) {
				String id = rs.getString("Cust_ID");
				String name = rs.getString("Cust_Name");
				String address = rs.getString("Cust_Address");
				String info = rs.getString("Cust_Info");
				System.out.println("Customer Data: "+id+" " +name+" " +address+" " +info);
			}
			rs.close();
			stmt.close();
			c.close();
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public void createCustomer() {
		try{
			//load Postgres driver
			Class.forName("org.postgresql.Driver");
			System.out.println("driver loaded");
			
			//create Postgres DB connection
			Connection c = DriverManager.getConnection("jdbc:postgresql://localhost:5432/CustomerDB", "postgres", "postgres");
			System.out.println("connection done");
			
			//create statement
			PreparedStatement stmt = 
					c.prepareStatement("INSERT INTO public.\"CustomerInformation\"(\"Cust_ID\", \"Cust_Name\", \"Cust_Address\", \"Cust_Info\") VALUES (?, ?, ?, ?);");
			
			
			
			ManageCustomer mng = new ManageCustomer();
			String json = mng.getCustomerFromJSON();
			
			JSONObject obj = new JSONObject(json);
			
			String id = obj.getString("Cust_ID");
	        String name = obj.getString("Cust_Name");
	        String address = obj.getString("Cust_Address");
	        String info = obj.getString("Cust_Info");
	        
	        System.out.println(id+" " + name+" " + address+" " + info);
	        System.out.println();
	        
	        stmt.setString(1,id);
		    stmt.setString(2,name);
		    stmt.setString(3,address);
		    stmt.setString(4,info);
		    
		    stmt.executeUpdate();
				System.out.println("Customer Data inserted");
			
			
			
			stmt.close();
			c.close();
			
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ManageCustomer cust = new ManageCustomer();
		cust.createCustomer();
//		cust.getCustomer();

	}

}
