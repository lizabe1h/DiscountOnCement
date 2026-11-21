package com.example.service;


import com.example.model.Order;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OrderProcessor {
  private IDiscount discountStrategy;

    public OrderProcessor(IDiscount discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public IDiscount getDiscountStrategy() {
        return discountStrategy;
    }

    public void assignDiscount(List<Order> orders) {
        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            int position = i + 1;
            double discount = discountStrategy.calculateDiscount(position);
            order.setDiscount(discount);
        }
    }

    public Map<String, Double> calculateTotals(List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        o -> o.getCompany().getName(), Collectors.summingDouble(o -> o.getTotalSum())
                ));
    }
}
