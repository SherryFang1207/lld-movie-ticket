package ticket;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Order {
    private final List<Ticket> tickets;
    private final LocalDateTime orderDate;

    public Order(List<Ticket> tickets, LocalDateTime orderDate) {
        this.tickets = tickets;
        this.orderDate = orderDate;
    }
    public void addTicket(Ticket ticket){
        this.tickets.add(ticket);
    }
    public BigDecimal calculateTotalPrice(){
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (Ticket ticket : this.tickets){
            totalAmount.add(ticket.getPrice());
        }
        return totalAmount;
    }
}
