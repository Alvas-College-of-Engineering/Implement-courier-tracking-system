public class StatusUpdater {

    // Update status with predefined flow
    public static void updateStatusFlow(Courier courier, String newStatus) {

        String[] statusFlow = {"Packed", "Shipped", "In Transit", "Out for Delivery", "Delivered"};
        int[] progressFlow = {10, 30, 60, 90, 100};

        for (int i = 0; i < statusFlow.length; i++) {
            if (statusFlow[i].equals(newStatus)) {
                courier.updateStatus(newStatus, getLocationByStatus(newStatus, courier), progressFlow[i]);
                System.out.println("✓ Status updated to: " + newStatus + " (" + progressFlow[i] + "%)");
                return;
            }
        }

        System.out.println("✗ Invalid status! Valid statuses: Packed, Shipped, In Transit, Out for Delivery, Delivered");
    }

    // Get location based on status
    public static String getLocationByStatus(String status, Courier courier) {
        switch (status) {
            case "Packed":
                return courier.getSource();
            case "Shipped":
                return "Distribution Center";
            case "In Transit":
                return "On the way";
            case "Out for Delivery":
                return "Delivery Station";
            case "Delivered":
                return courier.getDestination();
            default:
                return courier.getCurrentLocation();
        }
    }

    // Display all status options
    public static void displayStatusOptions() {
        System.out.println("\n─── Available Status Updates ───");
        System.out.println("1. Packed       (10%)");
        System.out.println("2. Shipped      (30%)");
        System.out.println("3. In Transit   (60%)");
        System.out.println("4. Out for Delivery (90%)");
        System.out.println("5. Delivered   (100%)");
        System.out.println("─────────────────────────────────");
    }
}
