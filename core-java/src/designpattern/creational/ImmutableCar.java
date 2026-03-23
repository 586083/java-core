package designpattern.creational;

import java.util.HashMap;
import java.util.Map;

public final class ImmutableCar {
    private final int doorSize;
    private final Map<String, String> details;

    public ImmutableCar(final int doorSize,final Map<String, String> details) {
        this.doorSize = doorSize;
        Map<String, String> tempDetails = new HashMap<>();
        details.forEach((k,v) -> {
            tempDetails.put(k, v);
        });
        this.details = tempDetails;
    }

    public int getDoorSize() {
        return doorSize;
    }

    public Map<String, String> getDetails() {
        Map<String, String> tempDetails = new HashMap<>();
        details.forEach((k,v) -> {
            tempDetails.put(k, v);
        });
        return tempDetails;
    }
}
