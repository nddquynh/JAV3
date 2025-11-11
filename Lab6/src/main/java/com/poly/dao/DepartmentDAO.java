package com.poly.dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.poly.util.XJDBC;
import com.poly.entity.Department;

public class DepartmentDAO {
    public List<Department> findAll() {
        List<Department> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM DEPARTMENTS";
            ResultSet rs = XJDBC.executeQuery(sql);
            while (rs.next()) {
                Department d = new Department();
                d.setId(rs.getString("Id"));
                d.setName(rs.getString("Name"));
                d.setDescription(rs.getString("Description"));
                list.add(d);
            }
            rs.getStatement().getConnection().close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
