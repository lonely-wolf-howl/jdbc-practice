package org.example;

import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class ConnectionManager {
  private static final String DB_DRIVER = "org.h2.Driver";
  private static final String DB_URL = "jdbc:h2:mem://localhost/~/jdbc-practice;MODE=MySQL;DB_CLOSE_DELAY=-1";
  private static final String DB_USERNAME = "username";
  private static final String DB_PASSWORD = "password";

  private static final int MAX_POOL_SIZE = 30;
  private static final int MIN_POOL_SIZE = 30;

  private static final DataSource dataSource;

  static {
    HikariDataSource hikariDataSource = new HikariDataSource();

    hikariDataSource.setDriverClassName(DB_DRIVER);
    hikariDataSource.setJdbcUrl(DB_URL);
    hikariDataSource.setUsername(DB_USERNAME);
    hikariDataSource.setPassword(DB_PASSWORD);

    hikariDataSource.setMaximumPoolSize(MAX_POOL_SIZE);
    hikariDataSource.setMinimumIdle(MIN_POOL_SIZE);

    dataSource = hikariDataSource;
  }

  public static Connection getConnection() {
    try {
      return dataSource.getConnection();
    } catch (SQLException e) {
      throw new IllegalStateException(e);
    }
  }

  public static DataSource getDataSource() {
    return dataSource;
  }
}