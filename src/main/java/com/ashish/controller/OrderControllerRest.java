package com.ashish.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashish.entity.Order;
import com.ashish.error.ErrorNotFound;
import com.ashish.service.IOrderMgmtService;

@RestController
public class OrderControllerRest {

	@Autowired
	private IOrderMgmtService orderService;
	
	
	@PostMapping("/save")
	public ResponseEntity<String> registerOrder(@RequestBody Order order){  // jaxan/entity/obj
		
		String saveOrder = orderService.saveOrder(order);
		return new ResponseEntity<String>(saveOrder,HttpStatus.CREATED);
	}
	
	@GetMapping("/fetch/{orderId}")
	public ResponseEntity<Order> getOrderDetails(@PathVariable Long orderId) throws ErrorNotFound{
		Order byId = orderService.findById(orderId);
		System.out.println(byId);
		return new ResponseEntity<Order>(byId,HttpStatus.OK);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Order>> getAllOrderDetails() throws Exception{
		List<Order> allOrder = orderService.getAllOrder();
		return new ResponseEntity<List<Order>>(allOrder,HttpStatus.OK);
	}
	
	@PatchMapping("/update/{id}/{customerName}")
	public ResponseEntity<String> updateCustomerNamewithOrderId(@PathVariable Long id,@PathVariable String customerName){
		String updateCustomerNameByid = orderService.updateCustomerNameByid(id, customerName);
		
		return new ResponseEntity<String>(updateCustomerNameByid,HttpStatus.OK);
	}
}
