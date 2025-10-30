public class ConversionBetweenFeetAndMet {

    public static double footToMeter(double foot) {
        return 0.305 * foot;
    }
   
    public static double meterToFoot(double meter) {
        return 3.279 * meter;
    }

    public static void main(String[] args) {
        System.out.println("Feet     Meters     |     Meters     Feet");
        System.out.println("---------------------------------------------");

        double feet = 1.0;
        double meters = 20.0;

        for (int i = 1; i <= 10; i++, feet++, meters += 5) {
            double metersConverted = footToMeter(feet);
            double feetConverted = meterToFoot(meters);
            System.out.printf("%-9.1f%-11.3f|     %-9.1f%.3f%n", feet, metersConverted, meters, feetConverted);
        }
    }
}

