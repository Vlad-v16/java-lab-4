package delivery.service;

import delivery.api.Trackable;
import delivery.model.Order;

// Сервіс відстеження приймає лише Trackable (ISP на рівні типів)
public class TrackingService {

    public String checkStatus(Trackable trackable, Order order) {
        return "-> Відстеження: " + trackable.getTrackingStatus(order);
    }
}