public interface ShipmentService {
    void addShipment(Shipment shipment);
    void deleteShipment(String trackingNumber);
    Shipment getShipment(String trackingNumber);
}

