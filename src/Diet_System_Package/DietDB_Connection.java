
package Diet_System_Package;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DietDB_Connection 
{
    public DietDB_Connection()throws SQLException,ClassNotFoundException
    {}
    SQLException SQL_excep;
    ClassNotFoundException CNF_excep;
    public static Connection Operations_conn;
    public Connection getConnection()
    {
        try
        {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            Operations_conn = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\DietDB.mdb","","LaRa");   
        }
        
        catch(SQLException | ClassNotFoundException sqlexcep)
        {
            System.out.println("Error :"+sqlexcep);
        }
        return Operations_conn;
    }
    public String get_SQLException()
    {
        return ""+SQL_excep;
    }
    public String get_ClassNotFoundException()
    {
        return ""+CNF_excep;
    }
}
