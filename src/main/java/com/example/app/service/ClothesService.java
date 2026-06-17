package com.example.app.service;

import java.util.List;

import com.example.app.domain.Clothes;

public interface ClothesService {
	
	List<Clothes> getClothesList();
	List<Clothes> getClothesList(Integer categoryId);
	Clothes getClothesById(Integer id);
	void addClothes(Clothes clothes);
	void editClothes(Clothes clothes);
	void deleteClothesById(Integer id);

}
