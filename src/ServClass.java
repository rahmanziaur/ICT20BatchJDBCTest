import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ServClass extends ConnClass {
    public boolean InsetDB(String name ) {
        this.getConnection();

        String sql = "INSERT INTO ICT19(FULL_NAME) VALUES(?)";

        try
        {
            ps = connection.prepareStatement(sql);
            ps.setString(1, name);
            //rs = ps.executeQuery();
            ps.executeUpdate();

            ps.close();
            //rs.close();
            connection.close();
            return true;
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        return false;
    }

    public List<Student> ReadFromDB() {
        List<Student> list = new ArrayList<Student>();
        Student std = null;
        this.getConnection();
        String sql ="select * from ict19";
        try
        {
            ps = connection.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next())
            {
                std = new Student();
                std.setId(rs.getInt(1));
                std.setFullName(rs.getString(2));
                list.add(std);
            }
            ps.close();
            rs.close();
            connection.close();
            return list;
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        return null;
    }

}
