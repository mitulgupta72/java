import java.io.*;
import java.util.*;

public class question_TCS_FA_JAVA {
    public static void main(String args[]) throws Exception {
        Scanner sc = new Scanner(System.in);
        
        // Read number of Car objects
        int n = sc.nextInt();
        Car[] cars = new Car[n];

        // Read car details and create Car objects
        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            sc.nextLine(); // consume newline
            String manufacturer = sc.nextLine();
            String model = sc.nextLine();
            double mileage = sc.nextDouble();
            sc.nextLine(); // consume newline
            cars[i] = new Car(id, manufacturer, model, mileage);
        }

        // Read search ID
        int searchId = sc.nextInt();
        
        // Call search method and handle result
        Car result = searchCarById(cars, searchId);
        if (result != null) {
            System.out.println("id-" + result.getId());
            System.out.println("manufacturer-" + result.getManufacturer());
            System.out.println("model-" + result.getModel());
            System.out.println("mileage-" + result.getMileage());
        } else {
            System.out.println("No Car found with mentioned attribute");
        }
        
        sc.close();
    }

    public static Car searchCarById(Car[] cars, int id) {
        for (Car car : cars) {
            if (car.getId() == id) {
                return car;
            }
        }
        return null;
    }
}

class Car {
    private int id;
    private String manufacturer;
    private String model;
    private double mileage;

    public Car(int id, String manufacturer, String model, double mileage) {
        this.id = id;
        this.manufacturer = manufacturer;
        this.model = model;
        this.mileage = mileage;
    }

    public int getId() {
        return id;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getModel() {
        return model;
    }

    public double getMileage() {
        return mileage;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setMileage(double mileage) {
        this.mileage = mileage;
    }
}
