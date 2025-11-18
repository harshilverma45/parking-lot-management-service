package com.parkinglot.entity;

import jakarta.persistence.*;
import com.parkinglot.Enums.VehicleType;

@Entity
@Table(name = "parking_spots")
public class ParkingSpot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long parkingSpotId;

    @Column(name = "is_empty", nullable = false, columnDefinition = "TINYINT(1) DEFAULT 1")
    private boolean empty = true;

    @Column(nullable = false)
    private Integer price;

    @Enumerated(EnumType.STRING)
    @Column(name = "spot_type", nullable = false)
    private VehicleType spotType;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "vehicle_id", referencedColumnName = "id")
    private Vehicle vehicle;

    public ParkingSpot() {}

    public ParkingSpot(VehicleType spotType, Integer price) {
        this.spotType = spotType;
        this.price = price;
        this.empty = true;
    }


    public Long getParkingSpotId() {
        return parkingSpotId;
    }

    public void setParkingSpotId(Long parkingSpotId) {
        this.parkingSpotId = parkingSpotId;
    }

    public boolean isEmpty() {
        return empty;
    }

    public void setEmpty(boolean empty) {
        this.empty = empty;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public VehicleType getSpotType() {
        return spotType;
    }

    public void setSpotType(VehicleType spotType) {
        this.spotType = spotType;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public synchronized boolean parkVehicle(Vehicle v) {
        if (!this.empty) {
            return false;
        }
        this.vehicle = v;
        this.empty = false;
        return true;
    }

    public synchronized void removeVehicle() {
        this.vehicle = null;
        this.empty = true;
    }

    @Override
    public String toString() {
        return "ParkingSpot{" +
                "id=" + parkingSpotId +
                ", empty=" + empty +
                ", price=" + price +
                ", spotType=" + spotType +
                ", vehicle=" + (vehicle != null ? vehicle.getVehicleNumber() : "none") +
                '}';
    }
}
