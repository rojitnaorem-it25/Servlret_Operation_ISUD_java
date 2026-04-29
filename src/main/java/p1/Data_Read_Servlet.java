package p1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;




@WebServlet("/Data_Read_Servlet")
public class Data_Read_Servlet extends HttpServlet 
{
	
	Connection con=null;
	Statement st=null;
	ResultSet rs=null;
	PreparedStatement ps=null;
	
	String id=null;
	String p_name=null;
	String p_address=null;
	String p_category=null;
	String p_age=null;
	
	String url="jdbc:mysql://localhost:3306/project_93";
	
    public void init()
    {
    	/*🔹 Driver Load 🔹*/
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Load Success");
			
			/*🔹Connection 🔹*/
			con=DriverManager.getConnection(url,"root","system");
			System.out.println("Connection is Successfull");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		//🔹=========Only String Data=========🔹//
		/*
		try
		{
			id=request.getParameter("read_data");
			
			ps=con.prepareStatement("SELECT * FROM p_staff WHERE id=?");
			ps.setString(1, "id");
			rs=ps.executeQuery();
			
			while(rs.next()==true)
			{
				id=rs.getString(1);
				p_name=rs.getString(2);
				p_address=rs.getString(3);
				p_category=rs.getString(4);
				p_age=rs.getString(5);
			}
			PrintWriter pw=response.getWriter();
			pw.println("Data read from id :"+id+" "+p_name+" "+p_address+" "+p_category+" "+p_age);
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		*/
		
		//============Integer And String Data=====================//
		/*
		 id int AI PK 
		student_name varchar(45) 
		student_class int 
		student_roll int
		 */
		
		try
		{
			int id=0;
			String student_name=null;
			int student_class=0;
			int student_roll=0;
			
			id=Integer.parseInt(request.getParameter("read_data"));
			/*
			 //=======if error:cannot parse null String==========//
			String data = request.getParameter("read_data");

			if (data != null) 
			{
			    id = Integer.parseInt(data);
			} 
			else 
			{
			    System.out.println("read_data parameter missing");
			}
			*/
			
			ps=con.prepareStatement("SELECT * FROM p_students WHERE id=?");
			
			ps.setInt(1, id);
			rs=ps.executeQuery();
			
			
			
			while(rs.next()==true)
			{
				
				id=rs.getInt("id");
				student_name=rs.getString("student_name");
				student_class=rs.getInt("student_class");
				student_roll=rs.getInt("student_roll");
			}
			
			PrintWriter pw=response.getWriter();
			pw.println("Data read from id : " +id+" "+student_name+" "+student_class+" "+student_roll);
			
			//===id check===/
			if(rs.next())
			{
				
			}
			else
			{
				response.sendRedirect("id_not_found.html");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
