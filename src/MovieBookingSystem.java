import location.Cinema;
import location.Seat;
import showing.Movie;
import showing.Screening;
import ticket.ScreeningManager;
import ticket.Ticket;

import java.math.BigDecimal;
import java.util.List;

public class MovieBookingSystem {
    private final List<Movie> movies;
    private final List<Cinema> cinemas;
    private final ScreeningManager screeningManager;

    public MovieBookingSystem(List<Movie> movies, List<Cinema> cinemas, ScreeningManager screeningManager) {
        this.movies = movies;
        this.cinemas = cinemas;
        this.screeningManager = screeningManager;
    }

    public void addCinema(Cinema cinema) {
        cinemas.add(cinema);
    }
    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    public void addScreening(Movie movie, Screening screening){
        screeningManager.addScreening(movie, screening);
    }
    public void bookTicket(Screening screening, Seat seat){
        BigDecimal price = seat.getPricingStrategy().getPrice();
        Ticket ticket = new Ticket(screening, seat, price);
        screeningManager.addTicket(screening, ticket);
    }

    public List<Screening> getScreeningsForMovie(Movie movie){
        return screeningManager.getScreeningsForMovie(movie);
    }
    public List<Seat> getAvailableSeatsForScreening(Screening screening){
        return screeningManager.getAvailableSeats(screening);
    }
    public List<Ticket> getTicketsForScreening(Screening screening){
        return screeningManager.getTicketsForScreening(screening);
    }
    public int getSoldTicketCountForScreening(Screening screening){
        return screeningManager.getTicketsForScreening(screening).size();
    }



}
