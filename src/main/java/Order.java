import java.time.LocalDateTime;
import java.util.Date;

public class Order {
    private Integer order_id;
    private Integer customer_id;
    private LocalDateTime date;
    private Double amount;
    private String status;

    public Order() {
    }

    public Order(Integer order_id, Integer customer_id, LocalDateTime date, Double amount, String status) {
        this.order_id = order_id;
        this.customer_id = customer_id;
        this.date = date;
        this.amount = amount;
        this.status = status;
    }

    public Integer getOrder_id() {
        return order_id;
    }

    public void setOrder_id(Integer order_id) {
        this.order_id = order_id;
    }

    public Integer getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(Integer customer_id) {
        this.customer_id = customer_id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
