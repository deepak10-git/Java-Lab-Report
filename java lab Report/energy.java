
abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energyGenerated;

    // Constructor
    EnergySource(int sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    // Abstract method
    abstract double calculateEfficiency();

    // Display source details
    void display() {
        System.out.println("Source ID: " + sourceId);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
        System.out.println("Efficiency: " + calculateEfficiency() + "%");
    }
}

// Derived class SolarEnergy
class SolarEnergy extends EnergySource {

    SolarEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    // Implement abstract method
    @Override
    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

// Derived class WindEnergy
class WindEnergy extends EnergySource {

    WindEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    // Implement abstract method
    @Override
    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

// Main class
public class energy{
    public static void main(String[] args) {

        // Dynamic method dispatch
        EnergySource e;

        // Solar energy object
        e = new SolarEnergy(101, "Solar Power", 4000);

        System.out.println("----- Solar Energy Details -----");
        e.display();

        System.out.println();

        // Wind energy object
        e = new WindEnergy(102, "Wind Power", 6000);

        System.out.println("----- Wind Energy Details -----");
        e.display();
    }
}
