import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TrackingService {

    private ArrayList<Courier> courierList = new ArrayList<>();
    private Map<String, Courier> courierMap = new HashMap<>();
    private int trackingCounter = 1;

    public String generateTrackingId() {
        return String.format("TRK%06d", trackingCounter++);
    }

    public void addCourier(Courier courier) {
        courierList.add(courier);
        courierMap.put(courier.getTrackingId(), courier);
    }

    public Courier searchCourier(String trackingId) {
        if (trackingId == null || trackingId.isEmpty()) {
            return null;
        }
        return courierMap.get(trackingId.trim().toUpperCase());
    }

    public List<Courier> getAllCouriers() {
        return new ArrayList<>(courierList);
    }

    public List<Courier> getPendingCouriers() {
        List<Courier> pending = new ArrayList<>();
        for (Courier courier : courierList) {
            if (!courier.getStatus().equals("Delivered")) {
                pending.add(courier);
            }
        }
        return pending;
    }

    public List<Courier> getDeliveredCouriers() {
        List<Courier> delivered = new ArrayList<>();
        for (Courier courier : courierList) {
            if (courier.getStatus().equals("Delivered")) {
                delivered.add(courier);
            }
        }
        return delivered;
    }

    public boolean updateCourierStatus(String trackingId, String status, String currentLocation, int progress) {
        Courier courier = searchCourier(trackingId);
        if (courier == null) {
            return false;
        }
        courier.updateStatus(status, currentLocation, progress);
        return true;
    }

    public String getStatisticsSummary() {
        int totalCouriers = courierList.size();
        int deliveredCount = getDeliveredCount();
        int pendingCount = totalCouriers - deliveredCount;
        double deliveryRate = totalCouriers == 0 ? 0.0 : (deliveredCount * 100.0) / totalCouriers;

        return String.format(
                "Total Couriers: %d\nDelivered: %d\nPending: %d\nDelivery Rate: %.2f%%\n",
                totalCouriers,
                deliveredCount,
                pendingCount,
                deliveryRate
        );
    }

    public int getTotalCouriers() {
        return courierList.size();
    }

    public int getDeliveredCount() {
        int count = 0;
        for (Courier courier : courierList) {
            if (courier.getStatus().equals("Delivered")) {
                count++;
            }
        }
        return count;
    }

    public int getPendingCount() {
        return getTotalCouriers() - getDeliveredCount();
    }
}
