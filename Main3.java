class Movie{
    String movieName;
    double ticketPrice;
    int availableSeats;
    int bookedSeats;

    Movie(String movieName,double ticketPrice,int availableSeats,int bookedSeats){
        this.movieName=movieName;
        this.ticketPrice=ticketPrice;
        this.availableSeats=availableSeats;
        this.bookedSeats=bookedSeats;
    }

    void bookTickets(int seats){
        if(seats>0&&seats<=availableSeats){
            bookedSeats+=seats;
            availableSeats-=seats;
            System.out.println("Tickets Booked: "+seats);
        }else{
            System.out.println("Seats not available");
        }
    }

    void cancelTickets(int seats){
        if(seats>0&&seats<=bookedSeats){
            bookedSeats-=seats;
            availableSeats+=seats;
            System.out.println("Tickets Cancelled: "+seats);
        }else{
            System.out.println("Invalid cancellation");
        }
    }

    void displaySeats(){
        System.out.println("Movie Name: "+movieName);
        System.out.println("Ticket Price: "+ticketPrice);
        System.out.println("Available Seats: "+availableSeats);
        System.out.println("Booked Seats: "+bookedSeats);
    }
}

public class Main3{
    public static void main(String[] args){
        Movie m1=new Movie("Pushpa",200,100,0);
        Movie m2=new Movie("RRR",250,80,0);

        m1.bookTickets(5);
        m1.cancelTickets(2);
        m1.displaySeats();

        m2.bookTickets(10);
        m2.displaySeats();
    }
}