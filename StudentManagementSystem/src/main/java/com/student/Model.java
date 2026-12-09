package com.student;

import java.sql.*;

public class Model {
	private String name;
	private String email;
	private int age;
	private String gender;
	private String address;
	private PreparedStatement ps=null;
	private Connection connect=null;
	private int rows;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}

	public int Register() {
		try {
			connect=JdbcUtill.getConnection();
			String sql="INSERT INTO students (name,email,age,gender,address) VALUES(?,?,?,?,?)";
			ps=connect.prepareStatement(sql);
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setInt(3, age);
			ps.setString(4, gender);
			ps.setString(5, address);
			rows=ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		finally {
			try {
				JdbcUtill.closeResources(ps, connect);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return rows;
	}
}
