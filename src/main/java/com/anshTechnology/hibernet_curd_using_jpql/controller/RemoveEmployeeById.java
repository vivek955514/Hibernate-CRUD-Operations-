package com.anshTechnology.hibernet_curd_using_jpql.controller;

import com.anshTechnology.hibernet_curd_using_jpql.entity.EmployeeDao;

public class RemoveEmployeeById {
    
public static void main(String[] args) {
		
		
		EmployeeDao  edao = new EmployeeDao();
		int e =	edao.removeEmployee(5);
		
		if(e!=0) {
			System.out.println("delete sucessfully");
		}
			

	}
}
