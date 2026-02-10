package solid_principles.single_responsibilities;

public class MarkerSRP {
    public String color;
    public String name;
    public int price;

    public MarkerSRP(String color, String name, int price) {
        this.color = color;
        this.name = name;
        this.price = price;
    }
}

// 1. responsibility of printing the marker
class MarkerPrinter {
    private MarkerSRP marker;

    public MarkerPrinter(MarkerSRP marker) {
        this.marker = marker;
    }

    public void printMarker() {
        System.out.println("Color: " + marker.color + ", Name: " + marker.name + ", Price: " + marker.price);
    }
}

// 2. responsibility of saving the marker to a database
class MarkerDatabase {
    private MarkerSRP marker;

    public MarkerDatabase(MarkerSRP marker) {
        this.marker = marker;
    }

    public void saveToDatabase() {
        System.out.println("Saving marker to database" + marker.name);
    }
}

// 3. responsibility of calculating the total price of the marker
class MarkerPriceCalculator {
    private MarkerSRP marker;

    public MarkerPriceCalculator(MarkerSRP marker) {
        this.marker = marker;
    }

    public int calculateTotalPrice() {
        return marker.price * 10;
    }
}

class Main {
    public static void main(String[] args) {
        MarkerSRP marker = new MarkerSRP("Red", "Marker", 10);
        MarkerPrinter markerPrinter = new MarkerPrinter(marker);
        MarkerDatabase markerDatabase = new MarkerDatabase(marker);
        MarkerPriceCalculator markerPriceCalculator = new MarkerPriceCalculator(marker);
        markerPrinter.printMarker();
        markerDatabase.saveToDatabase();
        System.out.println(markerPriceCalculator.calculateTotalPrice());
    }
}
