package App;

import jakarta.persistence.*;
import org.hibernate.annotations.Temporal;

import java.util.Date;
@Entity
@Table(name = "OrdersTable")
public class Order {
    public Order() {
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int order_id;
    private String customer_name;
    private String food_item;
    private int quantity;
    private  double total_amount;
//    @Temporal()
    private Date order_date;
    private boolean order_status;

    public Order(int order_id, String customer_name, String food_item, int quantity, double total_amount, Date order_date, boolean order_status) {
        this.order_id = order_id;
        this.customer_name = customer_name;
        this.food_item = food_item;
        this.quantity = quantity;
        this.total_amount = total_amount;
        this.order_date = order_date;
        this.order_status = order_status;
    }

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public String getFood_item() {
        return food_item;
    }

    public void setFood_item(String food_item) {
        this.food_item = food_item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotal_amount() {
        return total_amount;
    }

    public void setTotal_amount(double total_amount) {
        this.total_amount = total_amount;
    }

    public Date getOrder_date() {
        return order_date;
    }

    public void setOrder_date(Date order_date) {
        this.order_date = order_date;
    }

    public boolean isOrder_status() {
        return order_status;
    }

    public void setOrder_status(boolean order_status) {
        this.order_status = order_status;
    }

    @Override
    public String toString() {
        return "Order{" +
                "order_id=" + order_id +
                ", customer_name='" + customer_name + '\'' +
                ", food_item='" + food_item + '\'' +
                ", quantity=" + quantity +
                ", total_amount=" + total_amount +
                ", order_date=" + order_date +
                ", order_status=" + order_status +
                '}';
    }
}
