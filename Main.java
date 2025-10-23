public class Main {
    public static void main(String[] args) {
        // Создаем массив машин для тестирования
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2020, "Black", 25000.0, "A123BC"),
            new Car(2, "Honda", "Civic", 2019, "White", 22000.0, "B456DE"),
            new Car(3, "Toyota", "Corolla", 2021, "Red", 20000.0, "C789FG")
        };
	Car[] toyotaCars = getCarByBrand(cars, "Toyota");
        System.out.println("Найдено Toyota: " + toyotaCars.length + " машин");
        
  
        for (Car car : toyotaCars) {
            System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getYear());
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
}
