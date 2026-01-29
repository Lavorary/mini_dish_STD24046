import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Order {
    private Integer id;
    private String reference;
    private Instant creationDatetime;
    private List<DishOrder> dishOrderList;

    private Double totalAmountWithoutTax;
    private Double TotalAmountWithTax;

    private Sale sale;
    private paymentStatusEnum payment_status;



    public Order(){
        this.creationDatetime = Instant.now();
    }




    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public Sale getSale() {
        return sale;
    }

    public paymentStatusEnum getPayment_status() {
        return payment_status;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Instant getCreationDatetime() {
        return creationDatetime;
    }

    public void setCreationDatetime(Instant creationDatetime) {
        this.creationDatetime = creationDatetime;
    }

    public List<DishOrder> getDishOrderList() {
        return dishOrderList;
    }

    public void setDishOrderList(List<DishOrder> dishOrderList) {
        this.dishOrderList = dishOrderList;
    }

    public void setSale(Sale sale) {
        this.sale = sale;
    }

    public void setPayment_status(paymentStatusEnum payment_status) {
        this.payment_status = payment_status;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", reference='" + reference + '\'' +
                ", creationDatetime=" + creationDatetime +
                ", dishOrderList=" + dishOrderList +
                ", sale=" + sale +
                ", payment_status=" + payment_status +
                '}';
    }

    Double getTotalAmountWithoutVat() {
/*
        if (dishOrderList == null) {
            totalAmountWithoutTax = 0.0;
            return totalAmountWithoutTax;
        }

        totalAmountWithoutTax = dishOrderList.stream()
                .filter(Objects::nonNull)
                .filter(dishOrder -> dishOrder.getDish() != null && dishOrder.getDish().getPrice() != null)
                .mapToDouble(dishOrder -> dishOrder.getDish().getPrice() * dishOrder.getQuantity()
                )
                .sum();


        return totalAmountWithoutTax;*/
        throw new RuntimeException("Not implemented");
    }

    Double getTotalAmountWithVat() {
/*
        if(totalAmountWithoutTax == null){
            double totalWihoutVat = getTotalAmountWithoutVat();
            totalWihoutVat = totalWihoutVat * 0.1;
        }
        return totalAmountWithoutTax;
*/
        throw new RuntimeException("Not implemented");
    }


    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Order order)) return false;
        return Objects.equals(id, order.id) && Objects.equals(reference, order.reference) && Objects.equals(creationDatetime, order.creationDatetime) && Objects.equals(dishOrderList, order.dishOrderList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, creationDatetime, dishOrderList);
    }


}
