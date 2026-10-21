import location.Cinema;
import location.Layout;
import location.Room;
import location.Seat;
import rate.NormalRate;
import rate.PremiumRate;
import rate.PricingStrategy;
import rate.VIPRate;
import showing.Movie;
import showing.Screening;
import ticket.ScreeningManager;
import ticket.Ticket;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

public class Main {
    void main() {
        MovieBookingSystem system = new MovieBookingSystem(
                new ArrayList<>(),
                new ArrayList<>(),
                new ScreeningManager(new HashMap<>(), new HashMap<>())
        );

        Layout layout = createLayout();
        Room room = new Room("1", layout);
        Cinema cinema = new Cinema("AMC Metreon", "San Francisco", new ArrayList<>(List.of(room)));
        Movie dune = new Movie("Dune: Part Two", "Sci-Fi", 166);

        LocalDateTime eveningStart = LocalDateTime.of(2026, 10, 21, 19, 0);
        Screening evening = new Screening(dune, room, eveningStart, eveningStart.plusMinutes(166));
        LocalDateTime lateStart = LocalDateTime.of(2026, 10, 21, 21, 30);
        Screening late = new Screening(dune, room, lateStart, lateStart.plusMinutes(166));

        system.addCinema(cinema);
        system.addMovie(dune);
        system.addScreening(dune, evening);
        system.addScreening(dune, late);

        IO.println("=== Setup ===");
        IO.println(cinema.getName() + " @ " + cinema.getLocation() + " | Room " + room.getRoomNumber());
        IO.println(dune.getTitle() + " (" + dune.getGenre() + ")");
        IO.println("shows: " + evening.getStartTime() + "  and  " + late.getStartTime());
        IO.println();
        IO.println("Seat pricing (strategy on the seat; booking code does not branch on seat type):");
        for (Seat seat : layout.getAllSeats()) {
            IO.println("  " + describe(seat));
        }

        IO.println();
        IO.println("=== 19:00  book with Normal / Premium / VIP ===");
        Seat a1 = layout.getSeatByNumber("A1");
        bookAndLog(system, evening, a1);
        bookAndLog(system, evening, layout.getSeatByNumber("A3"));
        bookAndLog(system, evening, layout.getSeatByNumber("B2"));
        logSold(system, evening);

        IO.println();
        IO.println("=== Add a new strategy without touching Seat or bookTicket() ===");
        Seat a2 = layout.getSeatByNumber("A2");
        IO.println("  before: " + describe(a2));
        a2.setPricingStrategy(new StudentRate(new BigDecimal("8.00")));
        IO.println("  after:  " + describe(a2));
        bookAndLog(system, evening, a2);
        logSold(system, evening);

        IO.println();
        IO.println("=== Swap A1's strategy after it was already sold at 19:00 ===");
        Ticket a1EveningTicket = system.getTicketsForScreening(evening).getFirst();
        IO.println("  19:00 ticket still $" + a1EveningTicket.getPrice() + " (price copied at booking)");
        a1.setPricingStrategy(new VIPRate(new BigDecimal("28.00")));
        IO.println("  seat A1 now: " + describe(a1));
        IO.println("  21:30 books the same seat through the same bookTicket() call:");
        bookAndLog(system, late, a1);
        logSold(system, late);

        IO.println();
        IO.println("=== Ticket ledger ===");
        logTickets("19:00", system.getTicketsForScreening(evening));
        logTickets("21:30", system.getTicketsForScreening(late));
        IO.println();
        IO.println("bookTicket() always does: seat.getPricingStrategy().getPrice()");
        IO.println("Plug in a different strategy object; do not change the booking path.");
    }

    private static Layout createLayout() {
        Layout layout = new Layout(2, 3, new LinkedHashMap<>(), new HashMap<>());
        layout.addSeat("A1", 0, 0, new Seat("A1", new NormalRate(new BigDecimal("12.00"))));
        layout.addSeat("A2", 0, 1, new Seat("A2", new NormalRate(new BigDecimal("12.00"))));
        layout.addSeat("A3", 0, 2, new Seat("A3", new PremiumRate(new BigDecimal("18.00"))));
        layout.addSeat("B1", 1, 0, new Seat("B1", new PremiumRate(new BigDecimal("18.00"))));
        layout.addSeat("B2", 1, 1, new Seat("B2", new VIPRate(new BigDecimal("28.00"))));
        layout.addSeat("B3", 1, 2, new Seat("B3", new VIPRate(new BigDecimal("28.00"))));
        return layout;
    }

    private static void bookAndLog(MovieBookingSystem system, Screening screening, Seat seat) {
        system.bookTicket(screening, seat);
        IO.println("  booked " + describe(seat));
    }

    private static void logSold(MovieBookingSystem system, Screening screening) {
        IO.println(
                "  sold "
                        + system.getSoldTicketCountForScreening(screening)
                        + " | available "
                        + system.getAvailableSeatsForScreening(screening).size()
        );
    }

    private static void logTickets(String label, List<Ticket> tickets) {
        IO.println("  " + label + ":");
        for (Ticket ticket : tickets) {
            IO.println("    " + ticket.getSeat().getSeatNumber() + "  $" + ticket.getPrice());
        }
    }

    private static String describe(Seat seat) {
        PricingStrategy strategy = seat.getPricingStrategy();
        return seat.getSeatNumber()
                + "  "
                + strategy.getClass().getSimpleName()
                + "  $"
                + strategy.getPrice();
    }

    /**
     * Call-site strategy. {@link MovieBookingSystem#bookTicket} does not know this type.
     */
    private static final class StudentRate implements PricingStrategy {
        private final BigDecimal price;

        private StudentRate(BigDecimal price) {
            this.price = price;
        }

        @Override
        public BigDecimal getPrice() {
            return price;
        }
    }
}
