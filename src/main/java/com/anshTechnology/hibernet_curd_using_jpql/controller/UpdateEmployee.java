package com.anshTechnology.hibernet_curd_using_jpql.controller;

import com.anshTechnology.hibernet_curd_using_jpql.entity.EmployeeDao;

public class UpdateEmployee {
    
	
	public static void main(String[] args) {

		EmployeeDao edao = new EmployeeDao();
		int e = edao.updateEmployee(4);

		if (e >0) {
			System.out.println("update sucessfully "+e);
		}

	}
}
