package com.tap.DAO;

import java.util.List;

import com.tap.Model.Restaurent;

public interface RestaurentDAO  {
	void addRestaurent(Restaurent r);
	Restaurent getRestaurent(int RestaurentId);
	void deleteRestaurent(int RestaurentId);
	void updateRestaurent(Restaurent r);
	List<Restaurent> getAllRestaurent();
}
