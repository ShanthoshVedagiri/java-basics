package library;

import java.sql.*;

public class AddBooks {

public static void addbooks() throws Exception {	
		 String url = "jdbc:mysql://127.0.0.1:3306/library";
		 String username = "root";
	     String password = "0211";
	     
	     try {	    	 
	    	 Connection con = DriverManager.getConnection(url, username, password);
	    	 con.setAutoCommit(false);
	     
	    	 try {
	    	 String addBook = "Insert into books values (?,?,?,?,?)";		 
	    	 PreparedStatement pst = con.prepareStatement(addBook) ;
	    	 pst.setDouble(1, 101);
	    	 pst.setString(2, "Introduction To Java");
	    	 pst.setString(3, "Author1");
	    	 pst.setDouble(4, 150);
	    	 pst.setDouble(5, 5);
    		 int row1 = pst.executeUpdate();    

    		 String addBook2 = "Insert into books values (?,?,?,?,?)";		 
	    	 PreparedStatement pst1 = con.prepareStatement(addBook2) ;
	    	 pst1.setDouble(1, 102);
	    	 pst1.setString(2, "Introduction To MySQL");
	    	 pst1.setString(3, "Author2");
	    	 pst1.setDouble(4, 180);
	    	 pst1.setDouble(5, 10);
    		 int row2 = pst1.executeUpdate();    		 
    		         	
    		 if(row1 > 0 && row2 > 0){
    			 con.commit();
    			 System.out.println("transaction successful");
    		 }else {
    			 con.rollback();
    			 System.out.println("transaction filed");
    		 }}
    		 catch(Exception e) {
	    		 con.rollback();
	    		 e.printStackTrace();
	    	 } finally {
	    		 con.setAutoCommit(true);
	    		 con.close();
	    		 }
	    	 }catch(Exception e) {
	    		 e.printStackTrace();
	    		 }
	    	}
           
	          public static void main(String[] args) throws Exception {
	        	  addbooks();
	          }
		     }

