public class Courier {

    private String trackingId;
    private String senderName;
    private String receiverName;
    private String source;
    private String destination;
    private String currentLocation;
    private String status;
    private int progress;
    private long createdTime;

    // Constructor
    public Courier(String trackingId, String senderName,
                   String receiverName, String source,
                   String destination) {

        this.trackingId = trackingId;
        this.senderName = senderName;
        this.receiverName = receiverName;
        this.source = source;
        this.destination = destination;

        this.currentLocation = source;
        this.status = "Packed";
        this.progress = 10;
        this.createdTime = System.currentTimeMillis();
    }

    // Getters
    public String getTrackingId() {
        return trackingId;
    }

    public String getSenderName() {
        return senderName;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public String getStatus() {
        return status;
    }

    public int getProgress() {
        return progress;
    }

    public long getCreatedTime() {
        return createdTime;
    }

    // Method to update status
    public void updateStatus(String status,
                             String currentLocation,
                             int progress) {

        if (progress < 0 || progress > 100) {
            System.out.println("Invalid progress percentage!");
            return;
        }

        this.status = status;
        this.currentLocation = currentLocation;
        this.progress = progress;
    }

    // Display Method
    public void displayCourierDetails() {

        System.out.println("\n╔════════════════════════════════╗");
        System.out.println("║     COURIER TRACKING DETAILS    ║");
        System.out.println("╚════════════════════════════════╝");
        System.out.println("Tracking ID:      " + trackingId);
        System.out.println("Sender:           " + senderName);
        System.out.println("Receiver:         " + receiverName);
        System.out.println("Source:           " + source);
        System.out.println("Destination:      " + destination);
        System.out.println("Current Location: " + currentLocation);
        System.out.println("Status:           " + status);
        System.out.println("Progress:         " + progress + "%");
        System.out.println("═══════════════════════════════════");
    }

    // Method to display progress bar
    public void displayProgressBar() {
        System.out.print("Progress: [");
        int blocks = progress / 10;
        for (int i = 0; i < 10; i++) {
            if (i < blocks) {
                System.out.print("█");
            } else {
                System.out.print("░");
            }
        }
        System.out.println("] " + progress + "%");
    }

    @Override
    public String toString() {
        return "Courier{" +
                "trackingId='" + trackingId + '\'' +
                ", senderName='" + senderName + '\'' +
                ", receiverName='" + receiverName + '\'' +
                ", status='" + status + '\'' +
                ", progress=" + progress +
                '}';
    }
}
