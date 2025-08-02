-- Insert Authors
INSERT INTO authors (id, name, email) VALUES (1, 'J.K. Rowling', 'jk@example.com');
INSERT INTO authors (id, name, email) VALUES (2, 'George R.R. Martin', 'grrm@example.com');
INSERT INTO authors (id, name, email) VALUES (3, 'Agatha Christie', 'agatha@example.com');

-- Insert Categories
INSERT INTO categories (id, name) VALUES (1, 'Fantasy');
INSERT INTO categories (id, name) VALUES (2, 'Mystery');

-- Insert Users
INSERT INTO users (id, name, email, role) VALUES (1, 'Alice', 'alice@example.com', 'USER');
INSERT INTO users (id, name, email, role) VALUES (2, 'Bob', 'bob@example.com', 'ADMIN');

-- Insert Books
-- Each book has an author_id (foreign key to authors)
-- The user_id column represents which user (if any) has borrowed the book.
-- For books not currently borrowed, user_id is NULL.
INSERT INTO books (id, title, isbn, price, published_date, author_id, user_id) VALUES
(1, 'Harry Potter and the Sorcerer''s Stone', '9780439708180', 29.99, '1997-06-26', 1, NULL);
INSERT INTO books (id, title, isbn, price, published_date, author_id, user_id) VALUES
(2, 'A Game of Thrones', '9780553593716', 39.99, '1996-08-06', 2, NULL);
INSERT INTO books (id, title, isbn, price, published_date, author_id, user_id) VALUES
(3, 'Murder on the Orient Express', '9780062693662', 24.99, '1934-01-01', 3, NULL);
INSERT INTO books (id, title, isbn, price, published_date, author_id, user_id) VALUES
(4, 'The Hobbit', '9780261103344', 25.50, '1937-09-21', 2, 1);  -- Borrowed by User 1 (Alice)
INSERT INTO books (id, title, isbn, price, published_date, author_id, user_id) VALUES
(5, 'The Return of the King', '9780261102378', 28.50, '1955-10-20', 2, NULL);

-- Insert Join Table Data for Book-Category Relationships
-- This table, book_category, links books with their categories.
INSERT INTO book_category (book_id, category_id) VALUES (1, 1);  -- Harry Potter: Fantasy
INSERT INTO book_category (book_id, category_id) VALUES (2, 1);  -- A Game of Thrones: Fantasy
INSERT INTO book_category (book_id, category_id) VALUES (3, 2);  -- Murder on the Orient Express: Mystery
INSERT INTO book_category (book_id, category_id) VALUES (4, 1);  -- The Hobbit: Fantasy
INSERT INTO book_category (book_id, category_id) VALUES (5, 1);  -- The Return of the King: Fantasy
