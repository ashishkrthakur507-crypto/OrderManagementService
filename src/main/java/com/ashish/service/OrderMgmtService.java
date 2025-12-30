package com.ashish.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashish.entity.Order;
import com.ashish.error.ErrorNotFound;
import com.ashish.repository.OrderRepository;
@Service
public class OrderMgmtService implements IOrderMgmtService {

	@Autowired
	private OrderRepository orderRepo;
	
	@Override
	public String saveOrder(Order order) {
		System.out.println("OrderMgmtService.saveOrder()");
		Order orderDetails = orderRepo.save(order);
		return "New Order is Saved with ID :: "+orderDetails.getOrderId();
	}

	@Override
	public List<Order> getAllOrder() {
		System.out.println("OrderMgmtService.getAllOrder()");
		
		return orderRepo.findAll() ;
	}

	@Override
	public Order findById(Long id) {
		System.out.println("OrderMgmtService.findById()");
	    return orderRepo.findById(id)
	           .orElseThrow(() -> new ErrorNotFound("Order not found with id: " + id+" !!!"));
	}

	@Override
	public void deleteOrderById(Long id) {
		System.out.println("OrderMgmtService.deleteOrderById()");
		orderRepo.deleteById(id);

	}

	@Override
	public String updateCustomerNameByid(Long id,String customerName) {
		System.out.println("OrderMgmtService.updateCustomerNameByid()");
		 Order order = orderRepo.findById(id).get();
		 order.setCustomerName(customerName);
		 Long orderId = orderRepo.save(order).getOrderId();
		return orderId+" OrderID is  customer Name updated" ;
	}
	

}
