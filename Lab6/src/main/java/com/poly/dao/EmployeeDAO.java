package com.poly.dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.poly.util.XJDBC;
import com.poly.entity.Employee;

public class EmployeeDAO {
    public List<Employee> findAll() {
        List<Employee> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM EMPLOYEES";
            ResultSet rs = XJDBC.executeQuery(sql);
            while (rs.next()) {
                Employee e = new Employee();
                e.setId(rs.getString("Id"));
                e.setPassword(rs.getString("Password"));
                e.setFullname(rs.getString("Fullname"));
                e.setPhoto(rs.getString("Photo"));
                e.setGender(rs.getBoolean("Gender"));
                e.setBirthday(rs.getDate("Birthday"));
                e.setSalary(rs.getDouble("Salary"));
                e.setDepartmentId(rs.getString("DepartmentId"));
                list.add(e);
            }
            rs.getStatement().getConnection().close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
