
package JSP_Servlet_OnlineProductStore;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddProductDAO {

    public int k = 0;

    public int insert(ProductBean pb) {

        try {
            Connection con = DBConnection.getCon();

            PreparedStatement ps = con.prepareStatement(
                "insert into product_60 values(?,?,?,?,?)"
            );

            ps.setString(1, pb.getCode());
            ps.setString(2, pb.getName());
            ps.setDouble(3, pb.getPrice());
            ps.setInt(4, pb.getQty());
            ps.setString(5, pb.getImageUrl());

            k = ps.executeUpdate();
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return k;
    }
}
