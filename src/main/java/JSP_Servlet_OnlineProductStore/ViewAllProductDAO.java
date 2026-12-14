
package JSP_Servlet_OnlineProductStore;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ViewAllProductDAO {

    public ArrayList<ProductBean> al = new ArrayList<ProductBean>();

    public ArrayList<ProductBean> retrive() {

        try {
            Connection con = DBConnection.getCon();

            PreparedStatement ps = con.prepareStatement(
                "select * from product_60"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                ProductBean pb = new ProductBean();

                pb.setCode(rs.getString(1));
                pb.setName(rs.getString(2));
                pb.setPrice(rs.getDouble(3));
                pb.setQty(rs.getInt(4));
                pb.setImageUrl(rs.getString(5));

                al.add(pb);
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return al;
    }
}
