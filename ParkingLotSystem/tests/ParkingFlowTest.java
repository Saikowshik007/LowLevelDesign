import vehicles.Car;
import vehicles.VehicleType;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;

public class ParkingFlowTest {
    public static void main(String[] args) throws Exception {
        TicketingStrategy pricing = new FlatRateStrategy();
        ParkingFloor floor = newFloor();
        ParkingTicket first = floor.parkVehicle(new Car("A"));
        check(floor.unparkVehicle(first, pricing) == 0, "Immediate exit bills zero completed hours");
        expect(IllegalStateException.class, () -> floor.unparkVehicle(first, pricing));

        ParkingTicket second = floor.parkVehicle(new Car("B"));
        check(!first.ticketId().equals(second.ticketId()), "Sessions have different IDs");
        expect(IllegalStateException.class, () -> floor.unparkVehicle(first, pricing));
        check(floor.getAvailableParkingSpots().isEmpty(), "Stale ticket leaves new occupant parked");
        expect(IllegalArgumentException.class, () -> newFloor().unparkVehicle(second, pricing));

        expect(IllegalStateException.class, () -> floor.unparkVehicle(second, (type, duration) -> {
            throw new IllegalStateException("Pricing failed");
        }));
        check(floor.getAvailableParkingSpots().isEmpty(), "Pricing failure preserves occupancy");
        floor.unparkVehicle(second, pricing);
        check(floor.getAvailableParkingSpots().size() == 1, "Ticket remains usable after pricing failure");

        check(pricing.calculateAmount(VehicleType.CAR, Duration.ofMinutes(59)) == 0, "Partial hour");
        check(pricing.calculateAmount(VehicleType.CAR, Duration.ofHours(1)) == 12, "One hour");
        check(pricing.calculateAmount(VehicleType.CAR, Duration.ofMinutes(119)) == 12, "Completed hours");
        expect(IllegalArgumentException.class,
                () -> pricing.calculateAmount(VehicleType.CAR, Duration.ofSeconds(-1)));

        ParkingFloor concurrentFloor = newFloor();
        CountDownLatch start = new CountDownLatch(1);
        try (var pool = Executors.newFixedThreadPool(2)) {
            var a = pool.submit(() -> { start.await(); return concurrentFloor.parkVehicle(new Car("C")); });
            var b = pool.submit(() -> { start.await(); return concurrentFloor.parkVehicle(new Car("D")); });
            start.countDown();
            ParkingTicket ta = a.get();
            ParkingTicket tb = b.get();
            check((ta == null) != (tb == null), "Exactly one vehicle occupies the only spot");

            ParkingTicket winner = ta != null ? ta : tb;
            CountDownLatch exit = new CountDownLatch(1);
            var x = pool.submit(() -> { exit.await(); return tryExit(concurrentFloor, winner, pricing); });
            var y = pool.submit(() -> { exit.await(); return tryExit(concurrentFloor, winner, pricing); });
            exit.countDown();
            check(x.get() != y.get(), "Exactly one concurrent exit succeeds");
        }
        System.out.println("All parking flow checks passed");
    }

    private static ParkingFloor newFloor() {
        return new ParkingFloor(0, Map.of(VehicleType.CAR, 1), new SmallestFirstAvailability());
    }

    private static boolean tryExit(ParkingFloor floor, ParkingTicket ticket, TicketingStrategy pricing) {
        try {
            floor.unparkVehicle(ticket, pricing);
            return true;
        } catch (IllegalStateException expected) {
            return false;
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static void expect(Class<? extends RuntimeException> type, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException error) {
            if (type.isInstance(error)) return;
            throw error;
        }
        throw new AssertionError("Expected " + type.getSimpleName());
    }
}
