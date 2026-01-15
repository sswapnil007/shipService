import java.util.HashMap;
import java.util.Map;

public class ShipmentServiceImpl implements ShipmentService {

    private Map<String, Shipment> store = new HashMap<>();

    public void addShipment(Shipment shipment) {
        store.put(shipment.getTrackingNumber(), shipment);
    }

    public void deleteShipment(String trackingNumber) {
        store.remove(trackingNumber);
    }

    public Shipment getShipment(String trackingNumber) {
        return store.get(trackingNumber);
    }
}

