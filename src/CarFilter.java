import java.util.ArrayList;
import java.util.function.Predicate;

public class CarFilter {
    public static void main(String[] args) {
        ArrayList<Car> Cars = new ArrayList<>();
        Cars.add(new Car("Tesla Model 3",2021,true));
        Cars.add(new Car("Toyota Corolla",2012,false));
        Cars.add(new Car("Ford Mustang",2019,false));
        Cars.add(new Car("Nissan Leaf",2016,true));
        Cars.add(new Car("Honda Civic",2014,false));

        System.out.print("Cars made after 2018: ");
        printIf(Cars,car -> car.getYear() >2018 );
        System.out.print("\nElectric cars: ");
        printIf(Cars,car -> car.isElectric() );
        System.out.print("\nCars made before 2015 and not electric: ");
        printIf(Cars,car -> car.getYear()<2015 && !car.isElectric() );
    }

    public static void printIf(ArrayList<Car> Cars, Predicate<Car> condition){
        for(Car car: Cars){
            if (condition.test(car)){
                System.out.print(car.getModel());
            }
        }
    }

}
