import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CarRentalSys {

    private List<Car> cars;
    private List<Customer> customers;
    private List<Rental> rentals;

    public CarRentalSys(){
        this.cars = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.rentals = new ArrayList<>();
    }

    public void addCar(Car car){
        this.cars.add(car);
    }

    public void addCustomer(Customer customer){
        this.customers.add(customer);
    }

    public void addRental(Car car, Customer customer, int days){
        if(car.isAvailable()){
            car.rent();
            rentals.add(new Rental(car,customer,days));
        }
        else{
            System.out.println("Car is not available for rent!!!");
        }
    }

    public void returnCar(Car car){
        car.returnCar();
        Rental rentalToRemove = null;
        for(Rental rental : rentals){
            if(rental.getCar() == car){
                rentalToRemove = rental;
                break;
            }
        }

        if(rentalToRemove != null){
            rentals.remove(rentalToRemove);
            System.out.println("Car returned successfully");
        }
        else{
            System.out.println("Car was not rented");
        }
    }

    public void rentCar(Car car, Customer customer, int rentalDays){
        if(car == null || customer == null){
            System.out.println("Entered car or customer are invalid.");
            return;
        }
        if(rentalDays <= 0){
            System.out.println("Please enter rental days greater than 0");
            return;
        }

        boolean doubleBooking = rentals.stream()
                        .anyMatch(rental -> rental.getCar() == car && rental.getCustomer() == customer);


        car.rent();
        Rental newRental = new Rental(car,customer,rentalDays);
        rentals.add(newRental);
        System.out.println("Car successfully rented");
    }

    public void menu(){
        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.println("==== Car Rental System ====");
            System.out.println("1. Rent a Car");
            System.out.println("2. Return a Car");
            System.out.println("3/ Exit");
            System.out.println("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1:
                    System.out.println("\n== Rent a Car ==\n");
                    System.out.println("Enter your name: ");
                    String customerName = scanner.nextLine();

                    System.out.println("\n Available Cars: ");
                    for(Car car: cars){
                        if(car.isAvailable()){
                            System.out.println(car.getID() + " - " + car.getBrand() + " " + car.getModel());
                        }
                    }

                    System.out.println("Enter the car ID you want to rent:");
                    String carId = scanner.nextLine();

                    System.out.println("Enter the number of days for rental: ");
                    int rentalDays = scanner.nextInt();
                    scanner.nextLine();

                    Customer newCustomer = new Customer("CUS" + (customers.size() + 1), customerName);
                    addCustomer(newCustomer);

                    Car selectedCar = null;
                    for(Car car: cars){
                        if(car.getID().equals(carId) && car.isAvailable()){
                            selectedCar = car;
                        }
                    }

                    if(selectedCar != null){
                        double totalPrice = selectedCar.calculatePrice(rentalDays);
                        System.out.println("\n=== Rental Information ===\n");
                        System.out.println("Customer ID: " + newCustomer.getID());
                        System.out.println("Customer Name: " + newCustomer.getName());
                        System.out.println("Car: " + selectedCar.getBrand() + " " + selectedCar.getModel());
                        System.out.println("Rental Days: " + rentalDays);
                        System.out.printf("Total Price: $%.2f%n", totalPrice);

                        System.out.println("\nConfirm rental (Y/N): ");
                        String confirm = scanner.nextLine();

                        if(confirm.equals("Y")){
                            rentCar(selectedCar, newCustomer, rentalDays);
                            System.out.println("Car rented successfully");
                        }else {
                            System.out.println("\nRental Cancelled");
                        }
                    }
                    else{
                        System.out.println("\n invalid car selection or car not available for rent");
                    }
                    break;
                case 2:
                    System.out.println("\n ==Return a car ==\n");
                    System.out.println("Enter the car ID you want to return: ");
                    String carID = scanner.nextLine();

                    Car carToReturn = null;
                    for(Car car: cars){
                        if(car.getID().equals(carID) && !car.isAvailable()){
                            carToReturn = car;
                            break;
                        }
                    }

                    if(carToReturn != null){
                        Customer customer = null;
                        for(Rental rental: rentals){
                            if(rental.getCar() == carToReturn){
                                customer = rental.getCustomer();
                                break;
                            }
                        }

                        if(customer != null){
                            returnCar(carToReturn);
                            System.out.println("Car returned successfully by " + customer.getName());
                        }else{
                            System.out.println("Car was not rented or the rental information is missing");
                        }

                    }else{
                        System.out.println("Invalid car ID or car is not rented");
                    }
                    break;
                case 3: break; break;
                default:
                    System.out.println("Invalid choice. PLease enter a valid option");
            }




        }
    }



}
