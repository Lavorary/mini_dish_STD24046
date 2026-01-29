import java.time.Instant;

public class Sale {
    private int id;
    private Instant dateTime;
    private Order order;

    public int getId() {
        return id;
    }

    public Instant getDateTime() {
        return dateTime;
    }

    public Order getOrder() {
        return order;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setDateTime(Instant dateTime) {
        this.dateTime = dateTime;
    }

    public void setOrder(Order order) {
        this.order = order;
    }


}
