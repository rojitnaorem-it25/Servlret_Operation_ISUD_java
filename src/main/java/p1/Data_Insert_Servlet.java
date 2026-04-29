package p1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


@WebServlet("/Data_Insert_Servlet")
public class Data_Insert_Servlet extends HttpServlet 
{
	Connection con=null;
	PreparedStatement ps=null;
	String url="jdbc:mysql://localhost:3306/project_93";
	
	public void init()
	{
		try
		{
		//=====Driver Load=========//
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver fire");
			//=====Connection========//
			con=DriverManager.getConnection(url,"root","system");
			System.out.println("Connection fire");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
//	id varchar(20) PK 
//	p_name varchar(45) 
//	p_address varchar(45) 
//	p_category varchar(45) 
//	p_age varchar(45)
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String id=null;
		String p_name=null;
		String p_address=null;
		String p_category=null;
		String p_age=null;
		try
		{
			id=request.getParameter("id");
			p_name=request.getParameter("name");
			p_address=request.getParameter("address");
			p_category=request.getParameter("category");
			p_age=request.getParameter("age");
			
			ps=con.prepareStatement("INSERT INTO p_staff VALUES(?,?,?,?,?)");
			ps.setString(1, id);
			ps.setString(2, p_name);
			ps.setString(3, p_address);
			ps.setString(4, p_category);
			ps.setNString(5, p_age);
			
			int row=ps.executeUpdate();
			System.out.println(row);
			//====Go to HTML success Page ====//
			response.sendRedirect("data_success.html");
			
		}
		catch(Exception e)
		{
			response.sendRedirect("data.failled.html");
			e.printStackTrace();
		}
	}
}
