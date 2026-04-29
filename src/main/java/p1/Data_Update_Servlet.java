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


@WebServlet("/Data_Update_Servlet")
public class Data_Update_Servlet extends HttpServlet 
{
	Connection con=null;
	PreparedStatement ps=null;
	String url="jdbc:mysql://localhost:3306/project_93";
	
	public void init()
	{
		try
		{
			//====DriverLoad===//
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Load success");
			//=====Connection====//
			con=DriverManager.getConnection(url,"root","system");
			System.out.println("Connection Success");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
				/*
			//===data base table details===//
				id varchar(20) PK 
				p_name varchar(45) 
				p_address varchar(45) 
				p_category varchar(45) 
				p_age varchar(45)
				*/
	protected void doGet/*service*/(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String id=null;
		String name=null;
		String address=null;
		String category=null;
		String age=null;
		try
		{
			//===Data axcept from html form action ===//
			id=request.getParameter("id");
			name=request.getParameter("name");
			address=request.getParameter("address");
			category=request.getParameter("category");
			age=request.getParameter("age");
			
			//=======Update Query(sql)=======//
			ps=con.prepareStatement("UPDATE p_staff SET p_name=?,p_address=?,p_category=?,p_age=? WHERE id=?");
			
			//=== new data set(add) =====//
			ps.setString(1, name);
			ps.setString(2, address);
			ps.setString(3, category);
			ps.setString(4, age);
			ps.setString(5, id);
			
			int row=ps.executeUpdate();
			System.out.println(row);
			if(row == 1 )
			{
				response.sendRedirect("data_success.html");
			}
			else
			{
				response.sendRedirect("data.failled.html");
			}
			
		}
		catch(Exception e)
		{
				e.printStackTrace();
				response.sendRedirect("data.failled.html");
		}
		
	}
}
