public class Main {
    public static void main(String[] args) {
        // Native metric
        Measurement metric = new MetricMeasurement(1.0, 70.0, 25.0);
        System.out.println("Metric: " + metric.getLength() + " m, "
                + metric.getWeight() + " kg, "
                + metric.getTemperature() + " °C");

        // Adapt Metric -> Imperial
        ImperialData adaptedImperial = new MetricToImperialAdapter(metric);
        System.out.printf("From Metric: %.3f ft, %.3f lb, %.1f °F%n",
                adaptedImperial.getFeet(),
                adaptedImperial.getPounds(),
                adaptedImperial.getFahrenheit());

        // Imperial data
        ImperialData imperial = new ImperialData(3.0, 154.0, 77.0);
        System.out.println("Imperial: " + imperial.getFeet() + " feet, "
                + imperial.getPounds() + " pounds, "
                + imperial.getFahrenheit() + " °F");

        // Adapt Imperial -> Metric
        Measurement adaptedMetric = new ImperialToMetricAdapter(imperial);
        System.out.printf("From Imperial: %.3f m, %.3f kg, %.1f °C%n",
                adaptedMetric.getLength(),
                adaptedMetric.getWeight(),
                adaptedMetric.getTemperature());

    }
}