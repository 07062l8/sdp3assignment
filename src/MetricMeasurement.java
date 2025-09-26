public class MetricMeasurement implements Measurement{
    private final double meters;
    private final double kilograms;
    private final double celsius;

    public MetricMeasurement(double meters, double kilograms, double celsius){
        this.meters = meters;
        this.kilograms = kilograms;
        this.celsius = celsius;
    }

    @Override
    public double getLength(){
        return meters;
    }

    @Override
    public double getWeight(){
        return kilograms;
    }

    @Override
    public double getTemperature(){
        return celsius;
    }
}
