abstract class EnergySource {
    protected int sourceId;
    protected String sourceName;
    protected double energyGenerated;

    public EnergySource(int sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    public abstract double calculateEfficiency();

    public void displayDetails(String type) {
        System.out.printf("Source ID: %-4d | Name: %-15s | Energy: %,.2f kWh | Type: %-5s | Efficiency: %.2f%%\n",
                sourceId, sourceName, energyGenerated, type, calculateEfficiency());
    }
}

class SolarEnergy extends EnergySource {
    public SolarEnergy(int sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    @Override
    public double calculateEfficiency() {
        return (energyGenerated / 5000.0) * 100.0;
    }
}

class WindEnergy extends EnergySource {
    public WindEnergy(int sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    @Override
    public double calculateEfficiency() {
        return (energyGenerated / 8000.0) * 100.0;
    }
}

public class EnergyGridDemo {
    public static void main(String[] args) {
        System.out.println("=== Demonstrating Dynamic Method Dispatch ===\n");

        // Parent class reference pointing to child class objects
        EnergySource source;

        source = new SolarEnergy(201, "Sahara Array", 3850.00);
        source.displayDetails("Solar");

        source = new WindEnergy(305, "North Sea Farm", 6120.00);
        source.displayDetails("Wind");
System.out.println("Bharath U\n1WN52CS051");
    }
}
