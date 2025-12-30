package com.ashish.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="ORDER_API")
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Data
public class Order {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "order_seq")
	@SequenceGenerator(
	        name = "order_seq",
	        sequenceName = "ORDER_API_SEQ",
	        allocationSize = 1
	)
	private Long orderId;
	@Column(length = 30)
	@NonNull
	private String customerName;
	@Column(length = 30)
	@NonNull
	private String productName;
	@NonNull
	private Double quantity;
	@NonNull
	private Boolean status;
	
	
}
