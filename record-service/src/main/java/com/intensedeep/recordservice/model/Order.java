package com.intensedeep.recordservice.model;

import jakarta.persistence.Id;
import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    private Long id;
    private String orderId;
    private String item;
    private int quantity;
}
