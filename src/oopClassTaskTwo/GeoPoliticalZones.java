package oopClassTaskTwo;

import java.util.Arrays;

public enum GeoPoliticalZones {
    NORTH_CENTRAL(new String[]{"Benue", "FCT","Kogi", "Kwara", "Nasarawa", "Niger","Plateau"}),
    NORTH_EAST(new String[]{"Adamawa", "Bauchi", "Borno", "Gombe", "Taraba", "Yobe"}),
    NORTH_WEST(new String[]{"Kaduna", "Kastina", "Kano", "Kebbi", "Sokoto", "Jigawa", "Zamfara"}),
    SOUTH_EAST(new String[]{"Abia", "Anambra", "Enonyi", "Enugu", "Imo"}),
    SOUTH_SOUTH(new String[]{"Akwa_ibom", "Bayelsa", "Cross_river", "Delta", "Edo", "Rivers"}),
    SOUTH_WEST(new String[]{"Ekiti", "Lagos", "Osun", "Ondo", "Ogun", "Oyo"});



    private final String[] states;
    GeoPoliticalZones(String[] states) {
        this.states = states;
    }

    private String[] getStates() {
        return states;
    }

    public static GeoPoliticalZones getGeoPoliticalZoneState(String state) {
        for(GeoPoliticalZones geoPoliticalZones : GeoPoliticalZones.values()){
            if(Arrays.asList(geoPoliticalZones.getStates()).contains(state)){
                return geoPoliticalZones;
            }
        } throw new IllegalArgumentException("State " + state + " does not exist.");
    }
}
