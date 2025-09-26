public class ImperialData {
    private final double feet;
    private final double pounds;
    private final double fahrenheit;

    public ImperialData(double feet, double pounds, double fahrenheit){
        this.feet = feet;
        this.pounds = pounds;
        this.fahrenheit = fahrenheit;
    }

    public double getFeet(){
        return feet;
    }

    public double getPounds(){
        return pounds;
    }

    public double getFahrenheit(){
        return fahrenheit;
    }
}
