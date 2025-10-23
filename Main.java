public class Main {
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2018, "Black", 25000.0, "A123BC"),
            new Car(2, "Honda", "Civic", 2019, "White", 22000.0, "B456DE"),
            new Car(3, "Toyota", "Corolla", 2015, "Red", 20000.0, "C789FG"),
            new Car(4, "Toyota", "RAV4", 2020, "Blue", 30000.0, "D012HI")
        };
        
        Car[] toyotaCars = getCarByBrand(cars, "Toyota");
        System.out.println("Найдено Toyota: " + toyotaCars.length + " машин");
        
        int currentYear = java.time.Year.now().getValue();
        Car[] oldToyotas = getCarByBrandAndYearsOperational(cars, "Toyota", 5, currentYear);
        System.out.println("Toyota старше 5 лет: " + oldToyotas.length + " машин");
        
        for (Car car : oldToyotas) {
            System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getYear() + 
                             " (эксплуатируется " + (currentYear - car.getYear()) + " лет)");
        }
    }
    
    public static Car[] getCarByBrand(Car[] cars, String brand) {
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brand)) {
                count++;
            }
        }
        
        Car[] result = new Car[count];
        int index = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brand)) {
                result[index++] = car;
            }
        }
        
        return result;
    }
    
    public static Car[] getCarByBrandAndYearsOperational(Car[] cars, String brand, int years, int currentYear) {
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brand) && 
                (currentYear - car.getYear()) > years) {
                count++;
            }
        }
        
        Car[] result = new Car[count];
        int index = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brand) && 
                (currentYear - car.getYear()) > years) {
                result[index++] = car;
            }
        }
        
        return result;
    }
}
