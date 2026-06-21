package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Shop;

public interface ShopService {

	void add(Shop s); 
	List<Shop> display();
}
