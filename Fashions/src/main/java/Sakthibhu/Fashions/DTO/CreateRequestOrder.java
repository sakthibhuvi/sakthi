package Sakthibhu.Fashions.DTO;

import java.util.ArrayList;
import java.util.List;

public class CreateRequestOrder {

    private List<OrderItemDto> orderitems = new ArrayList<>();

    public List<OrderItemDto> getOrderitems() {
        return orderitems;
    }

    public void setOrderitems(List<OrderItemDto> orderitems) {
        this.orderitems = orderitems;
    }
}

