public class MetricToImperialAdapter extends ImperialData{
    public MetricToImperialAdapter(Measurement metric) {
        super(
                metric.getLength() / 0.3048, // meters -> feet
                metric.getWeight() * 2.205, // kg -> pounds
                metric.getTemperature() * 9.0/5.0 + 32 // C -> F
        );
    }
}
