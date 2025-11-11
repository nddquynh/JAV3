package poly.dao;

import java.util.List;
import poly.entity.*;

public interface DepartmentDAO {
	/**Truy vấn tất cả*/ 
	 List<Department> findAll(); 
	 /**Truy vấn theo mã*/ 
	 Department findById(String id); 
	 /**Thêm mới*/ 
	 void create(Department item); 
	 /**Cập nhật*/ 
	 void update(Department item); 
	 /**Xóa theo mã*/ 
	 void deleteById(String id); 
}
