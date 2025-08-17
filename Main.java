import java.util.*;

// ======= Custom Exceptions =======
class AverageCannotBeCalculatedException extends Exception {
    public AverageCannotBeCalculatedException(String msg) {
        super(msg);
    }
}

class NoMobileDetailsFoundException extends Exception {
    public NoMobileDetailsFoundException(String msg) {
        super(msg);
    }
}

// ======= Mobile Class =======
class Mobile {
    private int modelNumber;
    private String modelName;
    private double price;
    private int storageCapacity;

    public Mobile(int modelNumber, String modelName, double price, int storageCapacity) {
        this.modelNumber = modelNumber;
        this.modelName = modelName;
        this.price = price;
        this.storageCapacity = storageCapacity;
    }

    public int getModelNumber() {
        return modelNumber;
    }

    public String getModelName() {
        return modelName;
    }

    public double getPrice() {
        return price;
    }

    public int getStorageCapacity() {
        return storageCapacity;
    }
}

// ======= Brand Class =======
class Brand {
    private int brandId;
    private String brandName;
    private List<Mobile> mobileList;

    public Brand(int brandId, String brandName, List<Mobile> mobileList) {
        this.brandId = brandId;
        this.brandName = brandName;
        this.mobileList = mobileList;
    }

    public int getBrandId() {
        return brandId;
    }

    public String getBrandName() {
        return brandName;
    }

    public List<Mobile> getMobileList() {
        return mobileList;
    }
}

// ======= MobileService =======
class MobileService {   

    public Map<String, Double> calculateAveragePrice(List<Brand> brands)
            throws AverageCannotBeCalculatedException {
        Map<String, Double> avgMap = new LinkedHashMap<>();

        for (Brand brand : brands) {
            List<Mobile> mobiles = brand.getMobileList();
            if (mobiles == null || mobiles.isEmpty()) {
                throw new AverageCannotBeCalculatedException("Average cannot be calculated");
            }
            double sum = 0;
            for (Mobile m : mobiles) {
                sum += m.getPrice();
            }
            avgMap.put(brand.getBrandName(), sum / mobiles.size());
        }
        return avgMap;
    }

    public List<String> findMobilesInStorageRange(List<Brand> brands, int minStorage, int maxStorage)
            throws NoMobileDetailsFoundException {

        if (minStorage > maxStorage || minStorage < 0 || maxStorage < 0) {
            throw new NoMobileDetailsFoundException("No mobile found");
        }

        List<String> result = new ArrayList<>();
        for (Brand brand : brands) {
            for (Mobile mobile : brand.getMobileList()) {
                if (mobile.getStorageCapacity() >= minStorage && mobile.getStorageCapacity() <= maxStorage) {
                    result.add("Brand: " + brand.getBrandName() +
                            ", Model Number: " + mobile.getModelNumber() +
                            ", Model Name: " + mobile.getModelName() +
                            ", Price: " + mobile.getPrice() +
                            ", Storage: " + mobile.getStorageCapacity() + "GB");
                }
            }
        }

        if (result.isEmpty()) {
            throw new NoMobileDetailsFoundException("No mobile found");
        }
        return result;
    }
}

// ======= Main Class =======
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Brand> brandList = new ArrayList<>();

        int numberOfBrands = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < numberOfBrands; i++) {
            int brandId = Integer.parseInt(sc.nextLine().trim());
            String brandName = sc.nextLine().trim();
            int numberOfMobiles = Integer.parseInt(sc.nextLine().trim());

            List<Mobile> mobiles = new ArrayList<>();
            for (int j = 0; j < numberOfMobiles; j++) {
                int modelNumber = Integer.parseInt(sc.nextLine().trim());
                String modelName = sc.nextLine().trim();
                double price = Double.parseDouble(sc.nextLine().trim());
                int storage = Integer.parseInt(sc.nextLine().trim());
                mobiles.add(new Mobile(modelNumber, modelName, price, storage));
            }
            brandList.add(new Brand(brandId, brandName, mobiles));
        }

        int minStorage = Integer.parseInt(sc.nextLine().trim());
        int maxStorage = Integer.parseInt(sc.nextLine().trim());

        MobileService service = new MobileService();

        // Calculate Average Price
        try {
            Map<String, Double> avgPrices = service.calculateAveragePrice(brandList);
            System.out.println("Average Price of each brand:");
            avgPrices.forEach((brand, avg) -> System.out.println(brand + ": " + avg));
        } catch (AverageCannotBeCalculatedException e) {
            System.out.println("AverageCannotBeCalculatedException: " + e.getMessage());
        }

        // Find Mobiles in Range
        try {
            List<String> mobilesInRange = service.findMobilesInStorageRange(brandList, minStorage, maxStorage);
            System.out.println("Mobiles in the storage range (" + minStorage + "GB - " + maxStorage + "GB):");
            for (String mobileDetails : mobilesInRange) {
                System.out.println(mobileDetails);
            }
        } catch (NoMobileDetailsFoundException e) {
            System.out.println("NoMobileDetailsFoundException: " + e.getMessage());
        }

        sc.close();
    }
}
