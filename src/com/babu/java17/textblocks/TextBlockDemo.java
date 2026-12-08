package com.babu.java17.textblocks;

	public class TextBlockDemo {

	    public static void main(String[] args) {
	        // 1. Multi-line JSON payload without escape characters
	        String apiResponse = """
	                {
	                  "status": "SUCCESS",
	                  "developer": "Babu",
	                  "stack": ["Java 17", "Spring Boot", "Kafka"]
	                }
	                """;
	        System.out.println("--- JSON Text Block ---");
	        System.out.println(apiResponse);

	        // 2. Dynamic SQL query using .formatted()
	        String tableName = "orders";
	        String status = "DELIVERED";
	        String sqlQuery = """
	                SELECT order_id, customer_name, total_amount
	                FROM %s
	                WHERE status = '%s'
	                ORDER BY created_at DESC;
	                """.formatted(tableName, status);

	        System.out.println("--- Formatted SQL Query ---");
	        System.out.println(sqlQuery);
	    }
	}

