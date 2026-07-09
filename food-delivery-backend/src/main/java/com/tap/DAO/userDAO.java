package com.tap.DAO;

import java.util.List;

import com.tap.Model.User;

public interface userDAO {
		void addUser(User user);
		User getUser(int userId);
		void deleteUser(int userId);
		void updateUser(User user);
		User getUserByMail(String mail);
		List<User>getAllUser();
		
		
}
