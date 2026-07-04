package com.edgar.repository;

import com.edgar.model.Patient;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcPatientRepository implements Repository<Patient> {

    private final String jdbcUrl;

    public JdbcPatientRepository(String jdbcUrl) {
        if (jdbcUrl == null || jdbcUrl.isBlank()) {
            throw new IllegalArgumentException("JDBC URL must not be empty");
        }

        this.jdbcUrl = jdbcUrl;
        initializeDatabase();
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(jdbcUrl);
    }

    private void initializeDatabase() {
        String sql = """
                CREATE TABLE IF NOT EXISTS patients (
                    patient_id INT PRIMARY KEY,
                    first_name VARCHAR(100) NOT NULL,
                    last_name VARCHAR(100) NOT NULL,
                    age INT NOT NULL
                )
                """;

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            statement.execute(sql);

        } catch (SQLException e) {
            throw new RuntimeException("Could not initialize database", e);
        }
    }

    @Override
    public void save(Patient patient) {
        String sql = """
                INSERT INTO patients (patient_id, first_name, last_name, age)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, patient.getPatientId());
            statement.setString(2, patient.getFirstName());
            statement.setString(3, patient.getLastName());
            statement.setInt(4, patient.getAge());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Could not save patient", e);
        }
    }

    @Override
    public Optional<Patient> findById(int id) {
        String sql = """
                SELECT patient_id, first_name, last_name, age
                FROM patients
                WHERE patient_id = ?
                """;

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapRowToPatient(resultSet));
                }

                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Could not find patient by ID", e);
        }
    }

    @Override
    public List<Patient> findAll() {
        String sql = """
                SELECT patient_id, first_name, last_name, age
                FROM patients
                ORDER BY patient_id
                """;

        List<Patient> patients = new ArrayList<>();

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                patients.add(mapRowToPatient(resultSet));
            }

            return patients;

        } catch (SQLException e) {
            throw new RuntimeException("Could not find all patients", e);
        }
    }

    @Override
    public void delete(Patient patient) {
        String sql = """
                DELETE FROM patients
                WHERE patient_id = ?
                """;

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, patient.getPatientId());
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Could not delete patient", e);
        }
    }

    private Patient mapRowToPatient(ResultSet resultSet) throws SQLException {
        int patientId = resultSet.getInt("patient_id");
        String firstName = resultSet.getString("first_name");
        String lastName = resultSet.getString("last_name");
        int age = resultSet.getInt("age");

        return new Patient(patientId, firstName, lastName, age);
    }
}