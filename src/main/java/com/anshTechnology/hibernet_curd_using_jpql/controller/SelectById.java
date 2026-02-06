package com.anshTechnology.hibernet_curd_using_jpql.controller;

import java.util.List;

import com.anshTechnology.hibernet_curd_using_jpql.entity.Employee;
import com.anshTechnology.hibernet_curd_using_jpql.entity.EmployeeDao;



public class SelectById {
    
	
    
public static void main(String[] args) {
        
		 EmployeeDao  edao = new EmployeeDao();
	     List<Employee> eAll =	edao.getAllEmployee();
	     if(eAll!=null) {
	    	 for(Employee e:eAll) {
	    		 System.out.println(e);
	    	 }
	     }
	     else {
	    	 System.out.println("data not found");
	     }
	    
	   

	}
}
