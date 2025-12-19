import java.sql.*;
import java.util.*;
class Demo
{
	public static void main(String ar[]) throws Exception
	{
		Scanner sc=new Scanner(System.in);
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/mxpertz","root","root");
		Statement s=con.createStatement();
		int x;
		String product;
		int quantity;
		while(true)
		{
			System.out.println("\n");
			System.out.println("1. Add Products");
			System.out.println("2. Update product quantity");
			System.out.println("3. Remove product from the inventory");
			System.out.println("4. View all product");
			
			
			System.out.print("Enter Choice :");
			x=sc.nextInt();
			if(x <=4 && x>=1)
			{
				switch(x)
				{
					case 1:
							System.out.print("Enter product name : ");
							product=sc.next();
							System.out.print("Enter product quantity : ");
							quantity=sc.nextInt();
							s.executeUpdate("insert into inventory values('"+product+"','"+quantity+"')");
							System.out.println("Product added!");
							break;
							
					case 2:
							System.out.print("Enter product name : ");
							product=sc.next();
							System.out.print("Enter product quantity :");
							quantity=sc.nextInt();
							s.executeUpdate("update inventory set quantity='"+quantity+"' where product_name='"+product+"'");
							
							System.out.println("Quantity Updated!");
							break;
							
					case 3: 
							System.out.print("Enter product name : ");
							product=sc.next();
							s.executeUpdate("delete from inventory where product_name='"+product+"'");
							break;
							
					case 4: 
							ResultSet rs=s.executeQuery("select * from inventory");
							while(rs.next())
							{
								System.out.println(rs.getString(1)+"\t"+ rs.getInt(2));
							}
							break;
					
				}
		    }
			else
			{
				System.exit(0);
			}			
		}
	}
}