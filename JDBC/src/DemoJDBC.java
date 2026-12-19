import java.sql.*;

public class DemoJDBC{

    public static void main(String[] args) throws Exception{
        /*
        Steps
        import package
        load and register
        create connection
        create statement
        execute statement
        process the result
        close
         */

        //Optional line
//        Class.forName("org.postgresql.Driver");

        String url = "jdbc:postgresql://localhost:5432/Demo";
        String uname = "postgres";
        String pass = "root";
//        String sql = "insert into student values(5, 'John', 48)";
//        String sql = "update student set sname = 'Max' where sid = 5";
        // String sql = "delete from student where sid = 5 ";

//        String sql = "insert into student values(?, ?, ?)";


        int sid = 102;
        String sname = "Jasmine";
        int marks = 52;

//        String sql = "select sname from student where sid = 1";
        var sql = "select * from student";

        Connection con = DriverManager.getConnection(url, uname, pass);
        System.out.println("Connection established");

        Statement sc = con.createStatement();
        ResultSet rs = sc.executeQuery(sql);
//        rs.next();
//        System.out.println(rs.next());
//        String name = rs.getString("sname");
//        System.out.println("Name of the student is " + name);

        while(rs.next()){
            System.out.print(rs.getInt(1) + " ");
            System.out.print(rs.getString(2) + " ");
            System.out.println(rs.getInt(3));
        }


//        PreparedStatement st = con.prepareStatement(sql);
//        st.setInt(1, sid);
//        st.setString(2, sname);
//        st.setInt(3, marks);
//        st.execute();
//        



        con.close();
        System.out.println("Connection closed");




    }


}
