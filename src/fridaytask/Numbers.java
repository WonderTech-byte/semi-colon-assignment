package fridaytask;

public enum Numbers {
    ONE("1"),
    TWO("2"),
    THREE("3"),
    FOUR("4"),
    FIVE("5"),
    SIX("6"),
    SEVEN("7"),
    EIGTH("8"),
    NINE("9"),
    TEN("10");


    private String number;
    Numbers(String number){
        this.number = number;
    }


    public static Numbers getNumber(String number){
        return values()[Integer.parseInt(number)-1];
    }
}
