package Adarsh.com.Theatre_Seats_Booking_system;

public class BookingAgent {

    public static void main(String[] args) {

        int rows = 10;
        int totalSeats = 100;

        Theatre RodgerNYC = new Theatre("Richard Rodgers",
                rows, totalSeats);
        RodgerNYC.printSeatMap();

        bookSeat(RodgerNYC, 'A', 3);
        bookSeat(RodgerNYC, 'A', 3);

        bookSeat(RodgerNYC, 'B', 1);
        bookSeat(RodgerNYC, 'B', 11);
        bookSeat(RodgerNYC, 'M', 1);

        bookSeats(RodgerNYC, 4, 'B', 3, 10);
        bookSeats(RodgerNYC, 6, 'B', 'C', 3, 10);
        bookSeats(RodgerNYC, 4, 'B', 1, 10);
        bookSeats(RodgerNYC, 4, 'B','C', 1, 10);
        bookSeats(RodgerNYC, 1, 'B','C', 1, 10);
        bookSeats(RodgerNYC, 1, 'M','Z', 1, 10);
        bookSeats(RodgerNYC, 10, 'A','E', 1, 10);

    }

    private static void bookSeat(Theatre theatre, char row, int seatNo){
        String seat = theatre.reserverSeat(row, seatNo);
        if(seat != null){
            System.out.println("Congratulations! your reserved seat is "+ seat);
            theatre.printSeatMap();
        }
        else{
            System.out.println("Sorry! Unable to reserve your seat"+ row + seatNo);
        }
    }

    private static void bookSeats(Theatre theatre, int tickets, char minRow,
                                  int minSeat, int maxSeat){

        bookSeats(theatre, tickets, minRow, minRow, minSeat, maxSeat);
    }

    private static void bookSeats(Theatre theatre, int tickets,
                                  char minRow, char maxRow,
                                  int minSeat, int maxSeat){
        var seats = theatre.reserveSeats(tickets, minRow, maxRow, minSeat, maxSeat);
        if(seats != null){
            System.out.println("Congratulations! your reserved seats are " + seats);
            theatre.printSeatMap();
        }else{
            System.out.println("Sorry! No matching contiguous seats in rows: "
                    + minRow + " - " + maxRow);
        }
    }
}
