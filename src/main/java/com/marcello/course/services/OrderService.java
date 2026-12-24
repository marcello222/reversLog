package com.marcello.course.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.marcello.course.entities.Order;
import com.marcello.course.repositories.OrderRepository;
import com.marcello.course.services.exceptions.ResourceNotFoundException;

@Service
public class OrderService {
	
	
	@Autowired
	private OrderRepository repository;
	
	
	public List<Order> findAll() {
		return repository.findAll();
		
	}
	
	public Order findById(Long id) {
		Optional<Order> obj = repository.findById(id);
		return obj.orElseThrow(() -> new ResourceNotFoundException(id));
	}

	public List<Order> saveAll(List<Order> order) {
		return repository.saveAll(order);
	}

}
