public class Ticket {
    private Integer ticket_id;
    private Integer event_id;
    private Integer seat_id;
    private Integer hold_id;
    private Integer order_id;
    private String tier;
    private Double price;
    private String status;

    public Ticket() {
    }

    public Ticket(Integer ticket_id, Integer event_id, Integer seat_id, Integer hold_id, Integer order_id, String tier, Double price, String status) {
        this.ticket_id = ticket_id;
        this.event_id = event_id;
        this.seat_id = seat_id;
        this.hold_id = hold_id;
        this.order_id = order_id;
        this.tier = tier;
        this.price = price;
        this.status = status;
    }

    public Integer getTicket_id() {
        return ticket_id;
    }

    public void setTicket_id(Integer ticket_id) {
        this.ticket_id = ticket_id;
    }

    public Integer getEvent_id() {
        return event_id;
    }

    public void setEvent_id(Integer event_id) {
        this.event_id = event_id;
    }

    public Integer getSeat_id() {
        return seat_id;
    }

    public void setSeat_id(Integer seat_id) {
        this.seat_id = seat_id;
    }

    public Integer getHold_id() {
        return hold_id;
    }

    public void setHold_id(Integer hold_id) {
        this.hold_id = hold_id;
    }

    public Integer getOrder_id() {
        return order_id;
    }

    public void setOrder_id(Integer order_id) {
        this.order_id = order_id;
    }

    public String getTier() {
        return tier;
    }

    public void setTier(String tier) {
        this.tier = tier;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
