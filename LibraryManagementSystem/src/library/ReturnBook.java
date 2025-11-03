package library;
import java.sql.*;

public class ReturnBook {

	public static void returnBook() throws Exception {	
		 String url = "jdbc:mysql://127.0.0.1:3306/library";
		 String username = "root";
	         String password = "0211";
	     
	     try {	 
	    	 Connection con = DriverManager.getConnection(url, username, password);
	    	 con.setAutoCommit(false);
	     
	    	 try {
	    	 String returnBook = "Insert into book_return values (?,?,?)";		 
	    	 PreparedStatement pst = con.prepareStatement(returnBook) ;
	    	 pst.setDouble(1, 101);
	    	 pst.setDouble(2, 201);
	    	 Date sqlDate = Date.valueOf("2025-10-28"); 
	    	 pst.setDate(3, sqlDate);		 
	    	 int row1 = pst.executeUpdate();    

	    	 String updateBooks = "update books set stock = stock+1 where book_id = ?";		 
	    	 PreparedStatement pst2 = con.prepareStatement(updateBooks) ;
	    	 pst2.setDouble(1, 101);	    		 
	    	 int row2 = pst2.executeUpdate();    
  		 
   		         	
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
	          returnBook();
	          }

}
