package com.ashish.service;

import java.util.List;

import com.ashish.entity.Order;

public interface IOrderMgmtService {


	public String saveOrder(Order order);
	public List<Order> getAllOrder();
	public Order findById(Long id);
	public void deleteOrderById(Long id);
	public String updateCustomerNameByid(Long id,String customerName);
	
}
