package library;
import java.sql.*;

public class AddMember {

	public static void addmember() throws Exception {	
		 String url = "jdbc:mysql://127.0.0.1:3306/library";
		 String username = "root";
	     String password = "0211";
	     
	     try {	 
	    	 Connection con = DriverManager.getConnection(url, username, password);
	    	 con.setAutoCommit(false);
	     
	    	 try {
	    	 String addMember = "Insert into member values (?,?,?)";		 
	    	 PreparedStatement pst = con.prepareStatement(addMember) ;
	    	 pst.setDouble(1, 201);
	    	 pst.setString(2, "Shan");
	    	 pst.setString(3, "AnnaNagar");		 
	    	 int row1 = pst.executeUpdate();    

	    	 String addMember2 = "Insert into member values (?,?,?)";		 
	    	 PreparedStatement pst2 = con.prepareStatement(addMember2) ;
	    	 pst2.setDouble(1, 202);
	    	 pst2.setString(2, "Ravi");
	    	 pst2.setString(3, "Mogappair");		 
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
	        	  addmember();
	          }

}
