package com.smartparking;


import java.sql.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Scanner;

public class ExitSystem {

    public static void main(String[] args) {

        try {

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter Vehicle Number:");
            String vehicleNumber = sc.nextLine();

            Connection con = DBConnection.connect();

            String searchQuery =
                    "SELECT slot_id, entry_time FROM vehicle_entries " +
                    "WHERE vehicle_number=? AND exit_time IS NULL";

            PreparedStatement pst =
                    con.prepareStatement(searchQuery);

            pst.setString(1, vehicleNumber);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                int slotId = rs.getInt("slot_id");

                Timestamp entryTimestamp =
                        rs.getTimestamp("entry_time");

                LocalDateTime entryTime =
                        entryTimestamp.toLocalDateTime();

                LocalDateTime exitTime =
                        LocalDateTime.now();

                long hours =
                        Duration.between(entryTime, exitTime).toHours();

                if (hours == 0) {

                    hours = 1;

                }

                double fee = hours * 50;

                System.out.println("Slot Number: " + slotId);

                System.out.println("Parking Hours: " + hours);

                System.out.println("Parking Fee: Rs." + fee);

                String updateVehicleQuery =
                        "UPDATE vehicle_entries " +
                        "SET exit_time=NOW(), fee=? " +
                        "WHERE vehicle_number=? AND exit_time IS NULL";

                PreparedStatement pst2 =
                        con.prepareStatement(updateVehicleQuery);

                pst2.setDouble(1, fee);

                pst2.setString(2, vehicleNumber);

                pst2.executeUpdate();

                String freeSlotQuery =
                        "UPDATE parking_slots " +
                        "SET status='Free' WHERE slot_id=?";

                PreparedStatement pst3 =
                        con.prepareStatement(freeSlotQuery);

                pst3.setInt(1, slotId);

                pst3.executeUpdate();

                System.out.println("Vehicle Exited Successfully");

            } else {

                System.out.println("Vehicle Not Found");

            }

        } catch (Exception e) {

            System.out.println(e);

        }

    }

}