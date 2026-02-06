package com.anshTechnology.hibernet_curd_using_jpql.controller;

import com.anshTechnology.hibernet_curd_using_jpql.entity.Employee;
import com.anshTechnology.hibernet_curd_using_jpql.entity.EmployeeDao;

public class SaveEmployeeController {
     
public static void main(String[] args) {
		
		

		EmployeeDao  edao = new EmployeeDao();
//		
//		Employee  e1 = new Employee(3,"vivek","delhi",70000);
//		Employee  ed1= 	edao.saveEmployeeDao(e1);
//		
		for(int i =1;i<5;i++) {
		Employee  e1 = new Employee(8+i,"mivekyy","delhi",20000);	
		Employee  ed1= 	edao.saveEmployeeDao(e1);
		
		if(ed1!=null) {
			System.out.println("data save sucessfully");		}		
	}
		
		

	}
}
