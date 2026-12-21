public class App {
    public static void main(String[] args) throws Exception {
        int vehicleType = 1; // 1 for car, 2 for bike, 3 for truck
        double vehicleHeight = 1.75;
        int availableSpaces = 2;
        double parkingHours = 5;
        int customerAge = 60;
        int arrivalHour = 21;

        if (vehicleType < 1 || vehicleType > 3) {
            System.out.println("Invalid vehicle type.");
        }

        if (vehicleType == 3) {
            System.out.println("Trucks are not allowed. Get Out!");
            return;
        }
        if (vehicleHeight > 2.10) {
            System.out.println("Vehicles over 2.10 meters are not allowed. Get out!");
            return;
        }
        if (!(availableSpaces > 0)) {
            System.out.println("No available spaces. Get out!");
            return;
        }


        // Calculate Fee
        int fee = 0;
        if (parkingHours > 0.0) {
            if (vehicleType == 1) {
                fee += 3;
            } else {
                fee += 2;
            }
        } 
        if (parkingHours > 1) {
            if (vehicleType == 1) {
                fee += 6;
            } else {
                fee += 4;
            }
        } 
        if (parkingHours > 3) {
            if (vehicleType == 1) {
                fee += 10;
            } else {
                fee += 7;
            }
        } 
        if (parkingHours > 6) {
            if (vehicleType == 1) {
                fee += 15;
            } else {
                fee += 10;
            }
        }


        // Discout calculation
        double discount = 1.0;

        if (arrivalHour >= 20) {
            discount = 0.2;
        } else if (customerAge >= 65) {
            discount = 0.15;
        }

        double finalAmount = fee * (1-discount);

        if (vehicleType == 1) {
            System.out.println("Vehicle type: Car");
        } else if (vehicleType == 2) {
            System.out.println("Vehicle type: Motorcycle");
        }

        System.out.println("Your original parking fee is: " + fee + " €");
        System.out.println("The applied discount percentage: " + discount);
        System.out.println("The final parking fee is: " + finalAmount + " €");

    }
}
