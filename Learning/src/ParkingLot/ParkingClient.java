package ParkingLot;

import ParkingLot.Enum.VehicleType;
import ParkingLot.model.ParkingSpot;
import ParkingLot.model.Ticket;
import ParkingLot.model.Vehicle;
import ParkingLot.parkingLot.*;
import ParkingLot.payment.CashPayment;
import ParkingLot.payment.UPIPayment;
import ParkingLot.pricing.CostComputation;
import ParkingLot.pricing.FixedPricingStrategy;
import ParkingLot.spotLookupStrategy.ParkingSpotLookupStrategy;
import ParkingLot.spotLookupStrategy.RandomSpotLookupStrategy;
import ParkingLot.spotManager.FourWheelerSpotManager;
import ParkingLot.spotManager.ParkingSpotManager;
import ParkingLot.spotManager.TwoWheelerSpotManager;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingClient {
    public static void main(String[] args) {

        ParkingSpotLookupStrategy strategy = new RandomSpotLookupStrategy();

        Map<VehicleType, ParkingSpotManager> levelOneManagers = new HashMap<>();
        levelOneManagers.put(VehicleType.TWO_WHEELER,
                new TwoWheelerSpotManager(List.of(new ParkingSpot("L1-S1"),
                        new ParkingSpot("L1-S2")), strategy));

        levelOneManagers.put(VehicleType.FOUR_WHEELER,
                new FourWheelerSpotManager(List.of(new ParkingSpot("L1-S3")), strategy));

        ParkingLevel level1 = new ParkingLevel(
                1, levelOneManagers
        );

        Map<VehicleType, ParkingSpotManager> levelTwoManagers = new HashMap<>();
        levelTwoManagers.put(VehicleType.TWO_WHEELER,
                new TwoWheelerSpotManager(List.of(new ParkingSpot("L2-S1")), strategy));

        levelTwoManagers.put(VehicleType.FOUR_WHEELER,
                new FourWheelerSpotManager(List.of(new ParkingSpot("L2-S2"),
                        new ParkingSpot("L2-S3")), strategy));


        ParkingLevel level2 = new ParkingLevel(
                2, levelTwoManagers
        );

        ParkingBuilding parkingBuilding =
                new ParkingBuilding(
                        List.of(level1, level2),
                        new CostComputation(new FixedPricingStrategy())
                );

        ParkingLot parkingLot = new ParkingLot(
                parkingBuilding,
                new EntryGate(),
                new ExitGate(new CostComputation(new FixedPricingStrategy()))
        );


        Vehicle bike = new Vehicle("BIKE-101", VehicleType.TWO_WHEELER);
        Vehicle bike2 = new Vehicle("BIKE-102", VehicleType.TWO_WHEELER);
        Vehicle car = new Vehicle("CAR-201", VehicleType.FOUR_WHEELER);

        Ticket t1 = parkingLot.vehicleArrive(bike);
        Ticket t3 = parkingLot.vehicleArrive(bike2);
        Ticket t2 = parkingLot.vehicleArrive(car);

        parkingLot.vehicleExit(t1, new CashPayment());
        parkingLot.vehicleExit(t3, new CashPayment());
        parkingLot.vehicleExit(t2, new UPIPayment());
    }

}
