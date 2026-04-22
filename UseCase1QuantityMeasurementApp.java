/**
 * UseCase1QuantityMeasurementApp - Feet measurement equality.
 * Compares two feet measurements using value-based equality.
 *
 * Concepts covered:
 * - Encapsulation
 * - Immutability
 * - Overriding equals()
 * - Safe floating-point comparison with Double.compare()
 *
 * @author bujji
 * @version 1.0
 */
public class UseCase1QuantityMeasurementApp {

    static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        public double getValue() {
            return value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Feet other = (Feet) obj;
            return Double.compare(this.value, other.value) == 0;
        }

        @Override
        public int hashCode() {
            return Double.hashCode(value);
        }
    }

    public static void main(String[] args) {
        Feet firstMeasurement = new Feet(1.0);
        Feet secondMeasurement = new Feet(1.0);

        boolean isEqual = firstMeasurement.equals(secondMeasurement);

        System.out.println("====================================");
        System.out.println("   Quantity Measurement App (UC1)   ");
        System.out.println("   Module: Feet Measurement Equality");
        System.out.println("====================================");
        System.out.println("Input: " + firstMeasurement.getValue() + " ft and "
                + secondMeasurement.getValue() + " ft");
        System.out.println("Output: Equal (" + isEqual + ")");
    }
}
