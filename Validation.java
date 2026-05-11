package utils;

public class Validation {

    // Validate tracking ID format
    public static boolean isValidTrackingId(String trackingId) {
        if (trackingId == null || trackingId.isEmpty()) {
            return false;
        }
        return trackingId.matches("^[A-Z]{3}[0-9]{3,6}$");
    }

    // Validate name (only alphabets)
    public static boolean isValidName(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        return name.matches("^[a-zA-Z\\s]+$");
    }

    // Validate location
    public static boolean isValidLocation(String location) {
        if (location == null || location.isEmpty()) {
            return false;
        }
        return location.matches("^[a-zA-Z\\s]+$");
    }

    // Validate status
    public static boolean isValidStatus(String status) {
        return status.equals("Packed") ||
               status.equals("Shipped") ||
               status.equals("In Transit") ||
               status.equals("Out for Delivery") ||
               status.equals("Delivered");
    }

    // Validate progress percentage
    public static boolean isValidProgress(int progress) {
        return progress >= 0 && progress <= 100;
    }

    // Get progress based on status
    public static int getProgressByStatus(String status) {
        switch (status) {
            case "Packed":
                return 10;
            case "Shipped":
                return 30;
            case "In Transit":
                return 60;
            case "Out for Delivery":
                return 90;
            case "Delivered":
                return 100;
            default:
                return 0;
        }
    }
}
