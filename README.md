# Лабораторна робота № 4 - Розширюваний застосунок доставки з передачею залежностей ззовні (OCP, ISP, DIP)

Дисципліна: **Конструювання програмного забезпечення Java**  
Тема 4: *Абстрактні класи та інтерфейси. Принципи OCP, ISP, DIP*  
Варіант: **№ 1 - Доставка замовлень (`DeliveryService`): кур'єр, пошта, самовивіз (+ нове розширення поштомат); додаткова можливість - `Trackable`; друга залежність - `CostCalculator`** (`21 mod 5 = 1`)

## Архітектура
- `delivery.api` - інтерфейси `DeliveryMethod`, `Trackable` (ISP), `CostCalculator` (DIP).
- `delivery.impl` - абстрактний клас `AbstractTrackedDelivery` (усунення дублювання), реалізації `CourierDelivery`, `PostalDelivery`, `PickupDelivery` (без `Trackable`), `ParcelLockerDelivery` (нове розширення OCP), а також калькулятори вартості `WeightBasedCostCalculator`, `DistanceBasedCostCalculator`, `FlatRateCostCalculator`.
- `delivery.service` - центральний `DeliveryService` (отримує обидві залежності через конструктор) та `TrackingService`.
- `app.Main` - єдина точка збирання (Composition Root).

## Збірка та запуск

```bash
mvn clean package
java -jar target/java-lab-4-1.0-SNAPSHOT.jar
```