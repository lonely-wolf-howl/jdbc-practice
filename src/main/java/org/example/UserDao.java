package org.example;

import java.sql.SQLException;

public class UserDao {

  public void create(User user) throws SQLException {
    JdbcTemplate jdbcTemplate = new JdbcTemplate();

    String sql = "INSERT INTO USERS VALUES (?, ?, ?, ?)";
    jdbcTemplate.executeUpdate(sql, preparedStatement -> {
      preparedStatement.setInt(1, user.getUserId());
      preparedStatement.setString(2, user.getEmail());
      preparedStatement.setString(3, user.getPassword());
      preparedStatement.setString(4, user.getName());
    });
  }

  public User findByUserId(int userId) throws SQLException {
    JdbcTemplate jdbcTemplate = new JdbcTemplate();

    String sql = "SELECT userId, email, password, name FROM USERS WHERE userid = ?";
    return (User) jdbcTemplate.executeQuery(sql,
            preparedStatement -> preparedStatement.setInt(1, userId),
            resultSet -> new User(
                    resultSet.getInt("userId"),
                    resultSet.getString("email"),
                    resultSet.getString("password"),
                    resultSet.getString("name")
            ));
  }
}
