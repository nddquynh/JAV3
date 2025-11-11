package poly.dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import poly.entity.Employee;
import poly.utils.JDBC;

public class EmployeeDAOImpl implements EmployeeDAO {

	@Override
	public List<Employee> findAll() {
		String sql = "SELECT * FROM EMPLOYEES"; 
		  try { 
		   List<Employee> entities = new ArrayList<>(); 
		   Object[] values = {}; 
		   ResultSet resultSet = JDBC.executeQuery(sql, values); 
		   while (resultSet.next()) { 
		    Employee entity = new Employee(); 
		    entity.setId(resultSet.getString("Id"));
            entity.setPassword(resultSet.getString("Password"));
            entity.setFullname(resultSet.getString("Fullname"));
            entity.setPhoto(resultSet.getString("Photo"));
            entity.setGender(resultSet.getBoolean("Gender"));
            entity.setBirthday(resultSet.getDate("Birthday"));
            entity.setSalary(resultSet.getDouble("Salary"));
            entity.setDepartmentId(resultSet.getString("DepartmentId"));
            entities.add(entity);
		   } 
		   return entities; 
		  } catch (Exception e) { 
		   throw new RuntimeException(e); 
		  }
	}

	@Override
	public Employee findById(String id) {
		String sql = "SELECT * FROM EMPLOYEES WHERE Id=?";
	    try {
	        Object[] values = { id };
	        ResultSet rs = JDBC.executeQuery(sql, values);
	        if (rs.next()) {
	            Employee entity = new Employee();
	            entity.setId(rs.getString("Id"));
	            entity.setPassword(rs.getString("Password"));
	            entity.setFullname(rs.getString("Fullname"));
	            entity.setPhoto(rs.getString("Photo"));
	            entity.setGender(rs.getBoolean("Gender"));
	            entity.setBirthday(rs.getDate("Birthday"));
	            entity.setSalary(rs.getDouble("Salary"));
	            entity.setDepartmentId(rs.getString("DepartmentId"));
	            rs.getStatement().getConnection().close();
	            return entity;
	        }
	        rs.getStatement().getConnection().close(); // đóng connection nếu không tìm thấy
	        return null;
	    } catch (Exception e) {
	        throw new RuntimeException(e);
	    }
	}

	@Override
	public void create(Employee entity) {
		String sql = "INSERT INTO Employees (Id, Password, Fullname, Photo, Gender, Birthday, Salary, DepartmentId) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
	     try {
	         JDBC.executeUpdate(sql,
	                 entity.getId(),
	                 entity.getPassword(),
	                 entity.getFullname(),
	                 entity.getPhoto(),
	                 entity.isGender(),
	                 new java.sql.Date(entity.getBirthday().getTime()),
	                 entity.getSalary(),
	                 entity.getDepartmentId()
	         );
	     } catch (Exception e) {
	         throw new RuntimeException(e);
	     }
		
	}

	@Override
	public void update(Employee entity) {
		String sql = "UPDATE Employees SET Password=?, Fullname=?, Photo=?, Gender=?, Birthday=?, Salary=?, DepartmentId=? WHERE Id=?";
        try {
            JDBC.executeUpdate(sql,
                    entity.getPassword(),
                    entity.getFullname(),
                    entity.getPhoto(),
                    entity.isGender(),
                    new java.sql.Date(entity.getBirthday().getTime()),
                    entity.getSalary(),
                    entity.getDepartmentId(),
                    entity.getId()
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

	@Override
	public void deleteById(String id) {
		String sql = "DELETE FROM Employees WHERE Id = ?";
        try {
            JDBC.executeUpdate(sql, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
	}

}
