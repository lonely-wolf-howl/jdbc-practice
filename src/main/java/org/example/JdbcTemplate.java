package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcTemplate {

  @SuppressWarnings("SqlSourceToSinkFlow")
  public void executeUpdate(String sql,
                            PreparedStatementSetter preparedStatementSetter
  ) throws SQLException {
    try (Connection connection = ConnectionManager.getConnection();
         PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
      preparedStatementSetter.setPreparedStatement(preparedStatement);

      preparedStatement.executeUpdate();
    }
  }

  @SuppressWarnings("SqlSourceToSinkFlow")
  public Object executeQuery(String sql,
                             PreparedStatementSetter preparedStatementSetter,
                             RowMapper rowMapper
  ) throws SQLException {
    try (Connection connection = ConnectionManager.getConnection();
         PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

      preparedStatementSetter.setPreparedStatement(preparedStatement);

      try (ResultSet resultSet = preparedStatement.executeQuery()) {
        if (resultSet.next()) {
          return rowMapper.mapRow(resultSet);
        }
        return null;
      }
    }
  }
}
