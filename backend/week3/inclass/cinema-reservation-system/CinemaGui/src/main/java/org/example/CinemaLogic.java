package org.example;

import java.util.Arrays;

public class CinemaLogic {
    public static boolean reserveSeat(boolean[] seats, int seatNumber) {
        if (seatNumber>seats.length || seatNumber<1){
            return false;
        }
        if (!seats[seatNumber-1]) {
            seats[seatNumber-1] = true;
            return true;
        }
        return false;
        
    }
    public static boolean cancelReservation(boolean[] seats, int seatNumber) {
        if (seatNumber>seats.length || seatNumber<1){
            return false;
        }
        if (seats[seatNumber-1]) {
            seats[seatNumber-1] = false;
            return true;
        }
        return false;
    }
    public static int countAvailableSeats(boolean[] seats) {
        int count = 0;
        for (boolean seat : seats) {
            if (!seat) {
                count++;
            }
        }
        return count;
    }
    public static double calculateOccupancy(boolean[] seats) {
        double occupancy = (seats.length - countAvailableSeats(seats))/(double)(seats.length)*100.0;
        return occupancy;

    }
    public static void resetSeats(boolean[] seats) {
        Arrays.fill(seats,false);
    }
}
