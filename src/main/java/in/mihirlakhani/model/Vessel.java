/*
 * Holds a vessel's ID, name, speed, and type.
 */

package in.mihirlakhani.model;

import java.util.*;


public class Vessel {
    private String vesselId;
    private String vesselName;
    private double averageSpeed;
    private String vesselType;

    public Vessel() {
    }

    public Vessel(String vesselId, String vesselName, double averageSpeed, String vesselType) {
        this.vesselId = vesselId;
        this.vesselName = vesselName;
        this.averageSpeed = averageSpeed;
        this.vesselType = vesselType;
    }

    // Return the vessel ID.
    public String getVesselId() {
        return vesselId;
    }

    // Change the vessel ID.
    public void setVesselId(String vesselId) {
        this.vesselId = vesselId;
    }

    // Return the vessel name.
    public String getVesselName() {
        return vesselName;
    }

    // Change the vessel name.
    public void setVesselName(String vesselName) {
        this.vesselName = vesselName;
    }

    // Return the average speed.
    public double getAverageSpeed() {
        return averageSpeed;
    }

    // Change the average speed.
    public void setAverageSpeed(double averageSpeed) {
        this.averageSpeed = averageSpeed;
    }

    // Return the vessel type.
    public String getVesselType() {
        return vesselType;
    }

    // Change the vessel type.
    public void setVesselType(String vesselType) {
        this.vesselType = vesselType;
    }
}
