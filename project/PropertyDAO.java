import java.sql.*;
import java.util.*;

public class PropertyDAO {

    public void addProperty(Property p) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO property(title, city, rent, owner, photo) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, p.getTitle());
        ps.setString(2, p.getCity());
        ps.setInt(3, p.getRent());
        ps.setString(4, p.getOwner());
        ps.setString(5, p.getPhoto()); // PHOTO PATH

        ps.executeUpdate();
        con.close();
    }

    public List<Property> getAll() throws Exception {
        List<Property> list = new ArrayList<>();

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM property");

        while (rs.next()) {
            Property p = new Property(
                rs.getString("title"),
                rs.getString("city"),
                rs.getInt("rent"),
                rs.getString("owner"),
                rs.getString("photo")
            );
            list.add(p);
        }

        con.close();
        return list;
    }
}
