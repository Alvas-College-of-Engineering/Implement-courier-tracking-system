import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CourierDAO {

    // Save courier to database
    public static void saveCourier(Courier courier) {
        try {
            Connection con = DatabaseConnection.getConnection();
            if (con == null) return;

            String query = "INSERT INTO courier VALUES('" +
                    courier.getTrackingId() + "','" +
                    courier.getSenderName() + "','" +
                    courier.getReceiverName() + "','" +
                    courier.getSource() + "','" +
                    courier.getDestination() + "','" +
                    courier.getCurrentLocation() + "','" +
                    courier.getStatus() + "'," +
                    courier.getProgress() + ")";

            Statement stmt = con.createStatement();
            stmt.executeUpdate(query);
            stmt.close();
            con.close();

            System.out.println("✓ Courier saved to database!");

        } catch (Exception e) {
            System.out.println("✗ Error saving courier to database!");
            e.printStackTrace();
        }
    }

    // Get courier from database
    public static Courier getCourier(String trackingId) {
        try {
            Connection con = DatabaseConnection.getConnection();
            if (con == null) return null;

            String query = "SELECT * FROM courier WHERE tracking_id='" + trackingId + "'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            if (rs.next()) {
                Courier courier = new Courier(
                        rs.getString("tracking_id"),
                        rs.getString("sender_name"),
                        rs.getString("receiver_name"),
                        rs.getString("source_location"),
                        rs.getString("destination_location")
                );
                courier.updateStatus(
                        rs.getString("status"),
                        rs.getString("current_location"),
                        rs.getInt("progress")
                );

                stmt.close();
                con.close();
                return courier;
            }

            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println("✗ Error retrieving courier from database!");
            e.printStackTrace();
        }

        return null;
    }

    // Get all couriers from database
    public static List<Courier> getAllCouriers() {
        List<Courier> courierList = new ArrayList<>();

        try {
            Connection con = DatabaseConnection.getConnection();
            if (con == null) return courierList;

            String query = "SELECT * FROM courier";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Courier courier = new Courier(
                        rs.getString("tracking_id"),
                        rs.getString("sender_name"),
                        rs.getString("receiver_name"),
                        rs.getString("source_location"),
                        rs.getString("destination_location")
                );
                courier.updateStatus(
                        rs.getString("status"),
                        rs.getString("current_location"),
                        rs.getInt("progress")
                );
                courierList.add(courier);
            }

            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println("✗ Error retrieving couriers from database!");
            e.printStackTrace();
        }

        return courierList;
    }

    // Update courier in database
    public static void updateCourier(Courier courier) {
        try {
            Connection con = DatabaseConnection.getConnection();
            if (con == null) return;

            String query = "UPDATE courier SET " +
                    "status='" + courier.getStatus() + "', " +
                    "current_location='" + courier.getCurrentLocation() + "', " +
                    "progress=" + courier.getProgress() + " " +
                    "WHERE tracking_id='" + courier.getTrackingId() + "'";

            Statement stmt = con.createStatement();
            stmt.executeUpdate(query);
            stmt.close();
            con.close();

            System.out.println("✓ Courier updated in database!");

        } catch (Exception e) {
            System.out.println("✗ Error updating courier in database!");
            e.printStackTrace();
        }
    }

    // Delete courier from database
    public static void deleteCourier(String trackingId) {
        try {
            Connection con = DatabaseConnection.getConnection();
            if (con == null) return;

            String query = "DELETE FROM courier WHERE tracking_id='" + trackingId + "'";
            Statement stmt = con.createStatement();
            stmt.executeUpdate(query);
            stmt.close();
            con.close();

            System.out.println("✓ Courier deleted from database!");

        } catch (Exception e) {
            System.out.println("✗ Error deleting courier from database!");
            e.printStackTrace();
        }
    }

    // Get courier count
    public static int getCourierCount() {
        try {
            Connection con = DatabaseConnection.getConnection();
            if (con == null) return 0;

            String query = "SELECT COUNT(*) as count FROM courier";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            if (rs.next()) {
                int count = rs.getInt("count");
                stmt.close();
                con.close();
                return count;
            }

            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // Get delivered courier count
    public static int getDeliveredCount() {
        try {
            Connection con = DatabaseConnection.getConnection();
            if (con == null) return 0;

            String query = "SELECT COUNT(*) as count FROM courier WHERE status='Delivered'";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            if (rs.next()) {
                int count = rs.getInt("count");
                stmt.close();
                con.close();
                return count;
            }

            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
}
