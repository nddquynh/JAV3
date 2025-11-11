package poly.dao;

import java.util.List;

import poly.entity.Employee;

public interface EmployeeDAO {
	/**Truy vấn tất cả*/ 
	 List<Employee> findAll(); 
	 /**Truy vấn theo mã*/ 
	 Employee findById(String id); 
	 /**Thêm mới*/ 
	 void create(Employee entity); 
	 /**Cập nhật*/ 
	 void update(Employee entity); 
	 /**Xóa theo mã*/ 
	 void deleteById(String id); 
}
