INSERT INTO products (id, name, price) VALUES
  (RANDOM_UUID(), 'Notebook', 4.50),
  (RANDOM_UUID(), 'Pencil', 0.80),
  (RANDOM_UUID(), 'Backpack', 29.90);
INSERT INTO customers (id, full_name, email) VALUES
  (RANDOM_UUID(), 'Alice Doe', 'alice@example.com'),
  (RANDOM_UUID(), 'Bob Smith', 'bob@sample.org');
