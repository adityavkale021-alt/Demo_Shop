package com.example.demo.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Shop;
import com.example.demo.repository.ShopRepository;

@Service
public class ShopServiceimpl implements ShopService {

	@Autowired
	private ShopRepository sr;
	
	@Override
	public void add(Shop s) {
		// TODO Auto-generated method stub
		sr.save(s);
	}

	@Override
	public List<Shop> display() {
		// TODO Auto-generated method stub
		return sr.findAll();
	}

}
