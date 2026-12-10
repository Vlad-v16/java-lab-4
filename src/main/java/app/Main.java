package app;

import delivery.api.CostCalculator;
import delivery.impl.CourierDelivery;
import delivery.impl.DistanceBasedCostCalculator;
import delivery.impl.FlatRateCostCalculator;
import delivery.impl.ParcelLockerDelivery;
import delivery.impl.PickupDelivery;
import delivery.impl.PostalDelivery;
import delivery.impl.WeightBasedCostCalculator;
import delivery.model.Order;
import delivery.service.DeliveryService;
import delivery.service.TrackingService;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

// Єдина точка збирання застосунку (Composition Root)
public class Main {

    public static void main(String[] args) {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);

        Order order1 = new Order("1001", "Київ, вул. Хрещатик 22", 2.5, 14.0);
        Order order2 = new Order("1002", "Відділення № 15, Львів", 4.0, 540.0);
        Order order3 = new Order("1003", "Магазин на пр. Перемоги", 1.2, 0.0);
        Order order4 = new Order("1004", "Поштомат № 408, Київ", 1.8, 6.0);

        CostCalculator weightTariff = new WeightBasedCostCalculator(50.0, 20.0);
        CostCalculator distanceTariff = new DistanceBasedCostCalculator(40.0, 5.0);
        CostCalculator freeTariff = new FlatRateCostCalculator(0.0);

        TrackingService trackingService = new TrackingService();

        out.println("=== Конфігурація 1: Кур'єр + Тариф за вагою ===");
        CourierDelivery courier = new CourierDelivery();
        DeliveryService s1 = new DeliveryService(courier, weightTariff);
        out.println(s1.processOrder(order1));
        out.println(trackingService.checkStatus(courier, order1));

        out.println();
        out.println("=== Конфігурація 2: Кур'єр + Тариф за відстанню (незалежна заміна 2-ї залежності) ===");
        DeliveryService s2 = new DeliveryService(courier, distanceTariff);
        out.println(s2.processOrder(order1));

        out.println();
        out.println("=== Конфігурація 3: Пошта + Тариф за вагою ===");
        PostalDelivery postal = new PostalDelivery();
        DeliveryService s3 = new DeliveryService(postal, weightTariff);
        out.println(s3.processOrder(order2));
        out.println(trackingService.checkStatus(postal, order2));

        out.println();
        out.println("=== Конфігурація 4: Самовивіз + Фіксований тариф (без Trackable, без заглушок) ===");
        PickupDelivery pickup = new PickupDelivery("Центральний пункт видачі");
        DeliveryService s4 = new DeliveryService(pickup, freeTariff);
        out.println(s4.processOrder(order3));
        // trackingService.checkStatus(pickup, order3); // Не компілюється: PickupDelivery не є Trackable

        out.println();
        out.println("=== Конфігурація 5 (OCP): Нова реалізація Поштомат + Тариф за вагою ===");
        ParcelLockerDelivery locker = new ParcelLockerDelivery();
        DeliveryService s5 = new DeliveryService(locker, weightTariff);
        out.println(s5.processOrder(order4));
        out.println(trackingService.checkStatus(locker, order4));
        out.println("Додано ParcelLockerDelivery: DeliveryService.java змінено на 0 рядків");
    }
}