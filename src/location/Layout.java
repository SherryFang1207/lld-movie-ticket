package location;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Layout {
    private final int rows;
    private final int columns;
    private final Map<String, Seat> seatsByNumber;
    private final Map<Integer, Map<Integer, Seat>> seatsByPosition;

    public Layout(int rows, int columns, Map<String, Seat> seatsByNumber, Map<Integer, Map<Integer, Seat>> seatsByPosition) {
        this.rows = rows;
        this.columns = columns;
        this.seatsByNumber = seatsByNumber;
        this.seatsByPosition = seatsByPosition;
    }

    private void initializeLayout(){
        for (int i = 0; i < rows; i++){
            for (int j = 0; j < columns; j++){
                String seatNumber = i + "-" + j;
                addSeat(seatNumber, i, j, new Seat(seatNumber, null));
            }
        }
    }
    public void addSeat(String seatNumber, int row, int column, Seat seat){
        seatsByNumber.put(seatNumber,seat);
        seatsByPosition.computeIfAbsent(row, k -> new HashMap<>()).put(column,seat);

    }

    public Seat getSeatByNumber(String seatNumber){
        return seatsByNumber.get(seatNumber);
    }
    public Seat getSeatbyPosition(int row, int col){
        Map<Integer, Seat> rowSeats = seatsByPosition.get(row);
        return (rowSeats != null) ? rowSeats.get(col) : null;
    }

    public List<Seat> getAllSeats(){
        return List.copyOf(seatsByNumber.values());
    }
}
