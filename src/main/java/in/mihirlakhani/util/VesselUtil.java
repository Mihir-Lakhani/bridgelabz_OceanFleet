/*
 * Stores vessels and finds them by ID or highest speed.
 */

package in.mihirlakhani.util;

import in.mihirlakhani.model.Vessel;

import java.util.*;


public class VesselUtil {

    private List<Vessel> vesselList;

    public VesselUtil(){
        vesselList = new ArrayList<>();
    }

    // Search the saved vessels for this ID.
    public Optional<Vessel> getVesselById(String vesselId){
        if (vesselList.isEmpty()){
            return Optional.empty();
        }
        for (int i = 0; i < vesselList.size(); i++){
            if (vesselList.get(i).getVesselId().equals(vesselId)){
                return Optional.of(vesselList.get(i));
            }
        }
        return Optional.empty();
    }

    // Add this vessel to the fleet list.
    public void addVesselPerformance(Vessel vessel){
        vesselList.add(vessel);
    }

    // Compare the speeds to find the highest one.
    private Double scanAllForMaxSpeed(){
        Double maxSpeed = 0.0;

        if (vesselList.isEmpty()){
            return 0.0;
        }

        for (int i = 0; i < vesselList.size(); i++){
            maxSpeed = Math.max(maxSpeed, vesselList.get(i).getAverageSpeed());
        }
        return maxSpeed;
    }

    // Return every vessel tied for the highest speed.
    public List<Vessel> getHighestAvgSpeedVessels(){

        if (vesselList.isEmpty()){
            return new ArrayList<>();
        }
        Double maxSpeed = scanAllForMaxSpeed();

        List<Vessel> topSpeedVessels = new ArrayList<>();

        // Keep every vessel with the top speed, including ties.
        for (int i = 0; i < vesselList.size(); i++){
            if (vesselList.get(i).getAverageSpeed() == maxSpeed){
                topSpeedVessels.add(vesselList.get(i));
            }
        }

        return topSpeedVessels;
    }

    // Print one vessel's details.
    public void printVesselData(Vessel vessel){
        System.out.println(vessel.getVesselId()+"|"+
                vessel.getVesselName()+"|"+
                vessel.getVesselType()+"|"+
                vessel.getAverageSpeed());
    }

    // Print each vessel in the given list.
    public void printVesselListData(List<Vessel> listOfVessels){

        if (listOfVessels == null || listOfVessels.isEmpty()){
            System.out.println("No vessels found in the vessel list provided");
            return;
        }

        for (int i = 0; i < listOfVessels.size(); i++){
            printVesselData(listOfVessels.get(i));
            System.out.println();
        }
    }
}
