package org.example;

import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        final String URL = "jdbc:postgresql://localhost:5432/postgres";
        final String USER_NAME = "postgres";
        final String PASSWORD = "post";



                try {


                    Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD);
                    Statement statement = connection.createStatement();

                    // 1. Вывести все товары
                    System.out.println("1. Все товары:");
                    ResultSet rs = statement.executeQuery("SELECT * FROM products");

                    while (rs.next()) {
                        System.out.println(
                                rs.getInt("id") + " | " +
                                        rs.getString("productName") + " | " +
                                        rs.getString("manufacturer") + " | " +
                                        rs.getInt("quantity") + " | " +
                                        rs.getDouble("price"));
                    }

                    // 2. Вывести только названия товаров
                    System.out.println("\n2. Названия товаров:");
                    rs = statement.executeQuery("SELECT productName FROM products");

                    while (rs.next()) {
                        System.out.println(rs.getString("productName"));
                    }

                    // 3. Добавить новый товар
                    statement.executeUpdate(
                            "INSERT INTO products(productName, manufacturer, quantity, price) " +
                                    "VALUES('Magic Mouse', 'Apple', 10, 9500)"
                    );
                    System.out.println("\n3. Товар добавлен.");

                    // 4. Изменить цену Redmi Note 13 на 30000
                    statement.executeUpdate(
                            "UPDATE products SET price = 30000 " +
                                    "WHERE productName = 'Redmi Note 13'"
                    );
                    System.out.println("4. Цена изменена.");

                    // 5. Удалить AirPods Pro
                    statement.executeUpdate(
                            "DELETE FROM products WHERE productName = 'AirPods Pro'"
                    );
                    System.out.println("5. Товар удален.");

                    // 6. Вывести товары дороже 50000
                    System.out.println("\n6. Товары дороже 50000:");
                    rs = statement.executeQuery(
                            "SELECT * FROM products WHERE price > 50000"
                    );

                    while (rs.next()) {
                        System.out.println(
                                rs.getString("productName") + " - " +
                                        rs.getDouble("price"));
                    }

                    // 7. Вывести товары по цене от большей к меньшей
                    System.out.println("\n7. Сортировка по цене:");
                    rs = statement.executeQuery(
                            "SELECT * FROM products ORDER BY price DESC"
                    );

                    while (rs.next()) {
                        System.out.println(
                                rs.getString("productName") + " - " +
                                        rs.getDouble("price"));
                    }

                    // 8. Подсчитать количество товаров
                    rs = statement.executeQuery(
                            "SELECT COUNT(*) AS total FROM products"
                    );

                    if (rs.next()) {
                        System.out.println("\n8. Осталось товаров: " + rs.getInt("total"));
                    }

                    rs.close();
                    statement.close();
                    connection.close();

                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
        }

