-- Sample Publishers
INSERT IGNORE INTO publishers (id, name, email, country, publisher_type, established_date) VALUES
(1, 'Pearson Education', 'contact@pearson.com', 'UK', 'EDUCATIONAL', '1844-01-01'),
(2, 'O''Reilly Media', 'info@oreilly.com', 'USA', 'COMMERCIAL', '1978-06-01'),
(3, 'Springer Nature', 'support@springernature.com', 'Germany', 'RESEARCH', '2015-05-01'),
(4, 'McGraw Hill', 'help@mheducation.com', 'USA', 'EDUCATIONAL', '1888-01-01');

-- Optional: Sample Books
INSERT IGNORE INTO books (id, title, author, price, category, published_date, status, publisher_id) VALUES
(1, 'Effective Java', 'Joshua Bloch', 45.50, 'TECHNOLOGY', '2018-01-06', 'AVAILABLE', 2),
(2, 'Clean Code', 'Robert C. Martin', 40.00, 'TECHNOLOGY', '2008-08-01', 'AVAILABLE', 1),
(3, 'Outdated Anatomy Guide', 'John Smith', 30.00, 'MEDICAL', '2012-03-15', 'OUT_OF_STOCK', 3);
