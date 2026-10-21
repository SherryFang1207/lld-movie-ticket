package ticket;

import location.Seat;
import showing.Movie;
import showing.Screening;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ScreeningManager {
    private final Map<Movie, List<Screening>> screeningsByMovie;
    private final Map<Screening, List<Ticket>> ticketsByScreening;

    public ScreeningManager(Map<Movie, List<Screening>> screeningsByMovie, Map<Screening, List<Ticket>> ticketsByScreening) {
        this.screeningsByMovie = screeningsByMovie;
        this.ticketsByScreening = ticketsByScreening;
    }
    public void addScreening(Movie movie, Screening screening){
        screeningsByMovie.computeIfAbsent(movie, k -> new ArrayList<>()).add(screening);
    }
    public void addTicket(Screening screening, Ticket ticket){
        ticketsByScreening.computeIfAbsent(screening, l -> new ArrayList<>()).add(ticket);
    }
    public List<Screening> getScreeningsForMovie(Movie movie){
        return screeningsByMovie.getOrDefault(movie, new ArrayList<>());
    }
    public List<Ticket> getTicketsForScreening(Screening screening){
        return ticketsByScreening.getOrDefault(screening, new ArrayList<>());
    }
    public List<Seat> getAvailableSeats(Screening screening){
        List<Seat> allSeats = screening.getRoom().getLayout().getAllSeats();
        List<Ticket> bookedTickets = getTicketsForScreening(screening);

        List<Seat> availableSeats = new ArrayList<>(allSeats);
        for (Ticket ticket : bookedTickets){
            availableSeats.remove(ticket.getSeat());
        }
        return availableSeats;
    }

}
