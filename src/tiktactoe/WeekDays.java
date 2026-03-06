package tiktactoe;

public enum WeekDays {

    MONDAY("TUESDAY"),
    TUESDAY("MONDAY");

    private String types;

    WeekDays(String types){
        this.types = types;
    }


    public  WeekDays getType(WeekDays monday){
        return WeekDays.valueOf(types);
    }

}
