package com.example.employeemanagement;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;

@SpringBootApplication
@EnableTransactionManagement
@EnableCaching
@EnableScheduling
public class EmployeeManagementApplication {

	private final DataSource dataSource;
	public EmployeeManagementApplication(DataSource dataSource) {
		this.dataSource = dataSource;
	}

	public static void main(String[] args) {
		var context = SpringApplication.run(EmployeeManagementApplication.class, args);
		EmployeeManagementApplication app = context.getBean(EmployeeManagementApplication.class);

		app.createTables();
		app.insertInitialData();
	}

	public void createTables() {
		try (Connection conn = dataSource.getConnection();
			 Statement stmt = conn.createStatement()) {

			// Create company table
			String createCompanyTable = "CREATE TABLE IF NOT EXISTS company (" +
					"id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
					"name VARCHAR(255)" +
					")";
			stmt.execute(createCompanyTable);
			System.out.println("Company table created.");

			// Create address table
			String createAddressTable = "CREATE TABLE IF NOT EXISTS address (" +
					"id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
					"city VARCHAR(255), " +
					"state VARCHAR(255), " +
					"zip VARCHAR(20)" +
					")";
			stmt.execute(createAddressTable);
			System.out.println("Address table created.");

			// Create employee table
			String sql = "CREATE TABLE IF NOT EXISTS employee (" +
				"id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
				"name VARCHAR(255), " +
				"email VARCHAR(255), " +
				"phone VARCHAR(50), " +
				"created_by VARCHAR(100), " +
				"created_on TIMESTAMP" +
				")";

			stmt.execute(sql);
			System.out.println("Employee table created.");

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void insertInitialData() {
		try (Connection conn = dataSource.getConnection()) {

			// Insert companies
			String insertCompanySql = "INSERT INTO company (name) VALUES (?)";
			Long evokeCompanyId = null;
			Long techCorpId = null;
			try (PreparedStatement ps = conn.prepareStatement(insertCompanySql, Statement.RETURN_GENERATED_KEYS)) {
				ps.setString(1, "Evoke Technologies");
				ps.executeUpdate();
				var rs = ps.getGeneratedKeys();
				if (rs.next()) evokeCompanyId = rs.getLong(1);

				ps.setString(1, "Tech Corp");
				ps.executeUpdate();
				rs = ps.getGeneratedKeys();
				if (rs.next()) techCorpId = rs.getLong(1);

				System.out.println("Inserted companies");

				// Insert addresses
				String insertAddressSql = "INSERT INTO address (city, state, zip) VALUES (?, ?, ?)";
				try (PreparedStatement psAddr = conn.prepareStatement(insertAddressSql, Statement.RETURN_GENERATED_KEYS)) {
					psAddr.setString(1, "Hyderabad");
					psAddr.setString(2, "Telangana");
					psAddr.setString(3, "500081");
					psAddr.executeUpdate();
					rs = psAddr.getGeneratedKeys();
					Long hyderabadAddressId = null;
					if (rs.next()) hyderabadAddressId = rs.getLong(1);

					psAddr.setString(1, "Bengalore");
					psAddr.setString(2, "Karnataka");
					psAddr.setString(3, "560001");
					psAddr.executeUpdate();
					rs = psAddr.getGeneratedKeys();
					Long bangaloreAddressId = null;
					if (rs.next()) bangaloreAddressId = rs.getLong(1);

					System.out.println("Inserted addresses");

					String sql = "INSERT INTO employee (name, email, phone, created_by, created_on) VALUES (?, ?, ?, ?, ?)";
					try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

						pstmt.setString(1, "susmitha");
						pstmt.setString(2, "susmitha@example.com");
						pstmt.setString(3, "9876543210");
						pstmt.setString(4, "admin");
						pstmt.setObject(5, LocalDateTime.now());
						pstmt.executeUpdate();

						pstmt.setString(1, "kushal");
						pstmt.setString(2, "kushal@example.com");
						pstmt.setString(3, "1234567890");
						pstmt.setString(4, "system");
						pstmt.setObject(5, LocalDateTime.now());
						pstmt.executeUpdate();

						pstmt.setString(1, "madhuri");
						pstmt.setString(2, "madhuri@evoketechnologies.com");
						pstmt.setString(3, "1231231231");
						pstmt.setString(4, "admin");
						pstmt.setObject(5, LocalDateTime.now());
						pstmt.executeUpdate();

						System.out.println("Inserted employee records.");
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}