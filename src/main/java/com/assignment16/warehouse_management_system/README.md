To test the API and verify the data directly in the H2 database,
we can use the H2 Console (usually at http://localhost:8080/h2-console).

Here are the SQL queries categorized by the assignment tasks.

Basic CRUD Queries
   Use these to see if the Controller and Service are correctly persisting data.

View all products:

SQL

`SELECT * FROM products;`

Find a specific product by ID:

SQL

`SELECT * FROM products WHERE id = 1;`