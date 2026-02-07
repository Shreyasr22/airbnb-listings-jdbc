package dao;

import dto.Listing;
import util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ListingDAO {

    public void addListing(Listing l) {

        try (Connection con = DBUtil.getConnection()) {

            String sql = "INSERT INTO listing VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, l.getId());
            ps.setString(2, l.getTitle());
            ps.setString(3, l.getLocation());
            ps.setDouble(4, l.getPrice());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Listing getListing(int id) {

        Listing l = null;

        try (Connection con = DBUtil.getConnection()) {

            String sql = "SELECT * FROM listing WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                l = new Listing();
                l.setId(rs.getInt(1));
                l.setTitle(rs.getString(2));
                l.setLocation(rs.getString(3));
                l.setPrice(rs.getDouble(4));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return l;
    }

    public List<Listing> getAllListings() {

        List<Listing> list = new ArrayList<>();

        try (Connection con = DBUtil.getConnection()) {

            String sql = "SELECT * FROM listing";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Listing l = new Listing();
                l.setId(rs.getInt(1));
                l.setTitle(rs.getString(2));
                l.setLocation(rs.getString(3));
                l.setPrice(rs.getDouble(4));
                list.add(l);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void updateListing(Listing l) {

        try (Connection con = DBUtil.getConnection()) {

            String sql = "UPDATE listing SET title=?, location=?, price=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, l.getTitle());
            ps.setString(2, l.getLocation());
            ps.setDouble(3, l.getPrice());
            ps.setInt(4, l.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteListing(int id) {

        try (Connection con = DBUtil.getConnection()) {

            String sql = "DELETE FROM listing WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
