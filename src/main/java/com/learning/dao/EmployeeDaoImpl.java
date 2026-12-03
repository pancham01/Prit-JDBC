package com.learning.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import com.learning.entity.Employee;

public class EmployeeDaoImpl implements EmployeeDao {

	public static final String INSERT_QUERY = "INSERT INTO EMPLOYEE (ID, NAME, GENDER, SALARY) VALUES (%d,'%s','%s',%d)";
	public static final String UPDATE_QUERY = "UPDATE EMPLOYEE SET NAME = '%s' , SALARY = %d WHERE ID = %d";
	public static final String DELETE_QUERY = "DELETE FROM EMPLOYEE WHERE ID = %d";

	private static Connection connection;

	static {

		try {
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ducat", "root", "root");

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void saveEmployee(Employee employee) {

		try (Statement statement = connection.createStatement()) {

			statement.executeUpdate(String.format(INSERT_QUERY, employee.getId(), employee.getName(),
					employee.getGender(), employee.getSalary()));

			System.err.println(String.format(INSERT_QUERY, employee.getId(), employee.getName(), employee.getGender(),
					employee.getSalary()));

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void updateEmployee(Employee employee) throws SQLException {

		Statement statement = connection.createStatement();
		statement
				.executeUpdate(String.format(UPDATE_QUERY, employee.getName(), employee.getSalary(), employee.getId()));

		System.out.println(String.format(UPDATE_QUERY, employee.getName(), employee.getSalary(), employee.getId()));
	}

	@Override
	public void deleteEmployeeById(int id) {

		try (Statement statement = connection.createStatement()) {

			statement.executeUpdate(String.format(DELETE_QUERY, id));

			System.err.println(String.format(DELETE_QUERY, id));

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Employee getEmployeeById(int id) throws SQLException {

		Statement statement = connection.createStatement();

		ResultSet resultSet = statement.executeQuery("SELECT * FROM EMPLOYEE WHERE ID = " + id);
		System.err.println("SELECT * FROM EMPLOYEE WHERE ID = " + id);
		Employee e = new Employee();
		resultSet.next();

		e.setId(resultSet.getInt(1));
		e.setName(resultSet.getString(2));
		e.setGender(resultSet.getString(3));
		e.setSalary(resultSet.getInt(4));

		return e;
	}

	@Override
	public void printAllEmployee() throws SQLException {

		Statement statement = connection.createStatement();

		ResultSet resultSet = statement.executeQuery("SELECT * FROM EMPLOYEE");
		System.err.println("SELECT * FROM EMPLOYEE");

		while (resultSet.next()) {

			System.out.println("Id = " + resultSet.getInt(1) + "\t Name = " + resultSet.getString(2) + "\t Gender = "
					+ resultSet.getString(3) + "\t Salary = " + resultSet.getInt(4));

		}

	}

	@Override
	public List<Employee> getAllEmployee() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void printEmployeeByName(String name) throws SQLException {
		Statement statement = connection.createStatement();

		ResultSet resultSet = statement.executeQuery("SELECT * FROM EMPLOYEE WHERE NAME = '" + name + "'");
//		"SELECT * FROM EMPLOYEE WHERE NAME = 'jchfg' or '1 = 1'
		
		
		System.err.println("SELECT * FROM EMPLOYEE WHERE NAME = '" + name + "'");
		
		while (resultSet.next()) {

			System.out.println("Id = " + resultSet.getInt(1) + "\t Name = " + resultSet.getString(2) + "\t Gender = "
					+ resultSet.getString(3) + "\t Salary = " + resultSet.getInt(4));

		}

	}

}
