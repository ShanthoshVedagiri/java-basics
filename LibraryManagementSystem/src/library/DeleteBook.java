package library;
import java.sql.*;

public class DeleteBook {

	public static void deletebook() throws Exception{
		String url = "jdbc:mysql://127.0.0.1:3306/library";
		String username = "root";
		String password = "0211";
		
		 Connection con = DriverManager.getConnection(url, username , password);
		 con.setAutoCommit(true);
		 
		 String query = "delete from books where book_id =102";
		 PreparedStatement pst = con.prepareStatement(query) ;
		 pst.executeUpdate();
		 con.close();
	}
	public static void main(String[] args) throws Exception {
		deletebook();
		
	}


}
