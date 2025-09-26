public class ImperialToMetricAdapter implements Measurement{
    private final ImperialData imperial; //hold a reference to the object that contains the data to be adapted.

    public ImperialToMetricAdapter(ImperialData imperial) {
        this.imperial = imperial;
    }

    @Override
    public double getLength() {
        return imperial.getFeet() * 0.3048; // feet -> meters
    }

    @Override
    public double getWeight() {
        return imperial.getPounds() / 2.205; // pounds -> kg
    }

    @Override
    public double getTemperature() {
        return (imperial.getFahrenheit() - 32) * 5.0 / 9.0; // F -> C
    }
}
