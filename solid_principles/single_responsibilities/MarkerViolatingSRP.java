package solid_principles.single_responsibilities;

// this class is violating the single responsibility principle
// because it is doing three things
// 1. printing the marker
// 2. writing the marker to a Database
// 3. calculating the total price of the marker
public class MarkerViolatingSRP {
    private String color;
    private String name;
    private int price;

    public MarkerViolatingSRP(String color, String name, int price) {
        this.color = color;
        this.name = name;
        this.price = price;
    }

    // 1. responsibility of printing the marker
    public void printMarker() {
        System.out.println("Color: " + color + ", Name: " + name + ", Price: " + price);
    }

    // 2. responsibility of saving the marker to a database
    public void saveToDatabase() {
        System.out.println("Saving marker to database");
    }

    // 3. responsibility of calculating the total price of the marker
    public int calculateTotalPrice() {
        return price * 10;
    }
}

class Main {
    public static void main(String[] args) {
        MarkerViolatingSRP marker = new MarkerViolatingSRP("Red", "Marker", 10);
        marker.printMarker();
        marker.saveToDatabase();
        System.out.println(marker.calculateTotalPrice());
    }
}

/**
 * Problem with this approach is that if we want to change the way we print
 * the marker, we have to change the Marker class, which is not a good
 * practice. Also if we want to add a new way to print the marker, we have to
 * change the Marker class, which is not a good practice. Similarly for
 * database and price calculation.
 */