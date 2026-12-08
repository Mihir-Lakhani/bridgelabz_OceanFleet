/*
 * Checks vessel lookup and highest speed results.
 */

package in.mihirlakhani.util;

import in.mihirlakhani.model.Vessel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Checks vessel lookup and highest speed results.
class VesselUtilTest {
    @Test
    void findsVesselById() {
        VesselUtil vessels = new VesselUtil();
        vessels.addVesselPerformance(new Vessel("V1", "Sea Star", 30, "Cargo"));

        assertEquals("Sea Star", vessels.getVesselById("V1").orElseThrow().getVesselName());
        assertTrue(vessels.getVesselById("missing").isEmpty());
    }

    @Test
    void returnsAllVesselsTiedForTopSpeed() {
        VesselUtil vessels = new VesselUtil();
        vessels.addVesselPerformance(new Vessel("V1", "One", 30, "Cargo"));
        vessels.addVesselPerformance(new Vessel("V2", "Two", 20, "Cargo"));
        vessels.addVesselPerformance(new Vessel("V3", "Three", 30, "Cargo"));

        assertEquals(2, vessels.getHighestAvgSpeedVessels().size());
    }

    @Test
    void emptyFleetHasNoFastestVessel() {
        assertTrue(new VesselUtil().getHighestAvgSpeedVessels().isEmpty());
    }
}
