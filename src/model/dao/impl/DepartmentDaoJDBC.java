package model.dao.impl;

import db.DB;
import db.DbException;
import model.dao.DepartmentDao;
import model.entities.Department;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDaoJDBC implements DepartmentDao {

    private Connection connection;

    public DepartmentDaoJDBC(Connection connection){
        this.connection = connection;
    }

    @Override
    public void insert(Department obj) {

    }

    @Override
    public void update(Department obj) {

    }

    @Override
    public void deleteById(Integer id) {

    }

    @Override
    public Department findById(Integer id) {
        PreparedStatement statement = null;
        ResultSet resultSet = null;

        try{
            statement = connection.prepareStatement(
                    "SELECT * FROM department WHERE Id = ?");

            statement.setInt(1, id);
            resultSet = statement.executeQuery();
            if (resultSet.next()){
                Department department = new Department(resultSet.getInt("Id"), resultSet.getString("Name"));
                return department;
            }
            return null;
        }
        catch (SQLException e){
            throw new DbException (e.getMessage());
        }
        finally{
            DB.closeStatement(statement);
            DB.closeResultSet(resultSet);
        }
    }

    @Override
    public List<Department> findAll() {
        PreparedStatement statement = null;
        ResultSet resultSet = null;

        try{
            statement = connection.prepareStatement(
                    "SELECT * FROM department ORDER BY Name");

            resultSet = statement.executeQuery();

            List<Department> list = new ArrayList<>();

            while (resultSet.next()){

                Department department = new Department(resultSet.getInt("Id"), resultSet.getString("Name"));
                list.add(department);
            }
            return list;
        }
        catch (SQLException e){
            throw new DbException (e.getMessage());
        }
        finally{
            DB.closeStatement(statement);
            DB.closeResultSet(resultSet);
        }
    }
}

