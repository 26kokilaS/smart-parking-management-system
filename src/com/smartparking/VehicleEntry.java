package com.smartparking;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
public class VehicleEntry {

    public static void main(String[] args) throws SQLException {
    	Scanner sc = new Scanner(System.in);

    	System.out.println("Enter Vehicle Number:");
    	String vehicleNumber = sc.nextLine();

    	System.out.println("Enter Owner Name:");
    	String ownerName = sc.nextLine();
    	Connection con = DBConnection.connect();
    	String slotQuery = "SELECT slot_id FROM parking_slots WHERE status='Free' LIMIT 1";

    	PreparedStatement pst1 = con.prepareStatement(slotQuery);
        int slotId=0;
    	ResultSet rs = pst1.executeQuery();
    	if (rs.next()) {

    	    slotId= rs.getInt("slot_id");

    	    System.out.println("Allocated Slot: " +slotId );

    	} else {

    	    System.out.println("No Slots Available");

    	}
    	String insertQuery = "INSERT INTO vehicle_entries " +
    	        "(vehicle_number, owner_name, slot_id, entry_time) " +
    	        "VALUES (?, ?, ?, NOW())";

    	PreparedStatement pst2 = con.prepareStatement(insertQuery);

    	pst2.setString(1, vehicleNumber);
    	pst2.setString(2, ownerName);
		pst2.setInt(3, slotId);

    	pst2.executeUpdate();
    	String updateQuery = "UPDATE parking_slots SET status='Occupied' WHERE slot_id=?";

    	PreparedStatement pst3 = con.prepareStatement(updateQuery);

    	pst3.setInt(1, slotId);

    	pst3.executeUpdate();
    	System.out.println("Vehicle Parked Successfully");

    }
}
