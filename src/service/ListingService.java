package service;

import dao.ListingDAO;
import dto.Listing;

import java.util.List;

public class ListingService {

    private ListingDAO dao = new ListingDAO();

    public void addListing(Listing l) {

        if (l.getPrice() <= 0) {
            System.out.println("Invalid price ❌");
            return;
        }

        dao.addListing(l);
        System.out.println("Listing added ✅");
    }

    public Listing getListing(int id) {
        return dao.getListing(id);
    }

    public List<Listing> getAllListings() {
        return dao.getAllListings();
    }

    public void updateListing(Listing l) {
        dao.updateListing(l);
        System.out.println("Updated 🔄");
    }

    public void deleteListing(int id) {
        dao.deleteListing(id);
        System.out.println("Deleted 🗑");
    }
}
