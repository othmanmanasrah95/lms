# Postman JSON Dataset

Use these files as request bodies in Postman.

Recommended order:
1. 01_post_author.json -> POST /api/authors
2. 03_post_category.json -> POST /api/categories
3. 05_post_book.json -> POST /api/books
4. 08_post_borrower.json -> POST /api/borrowers

Update tests:
- 02_put_author_1.json -> PUT /api/authors/1
- 04_put_category_1.json -> PUT /api/categories/1
- 06_put_book_1.json -> PUT /api/books/1
- 07_put_book_1_change_author_category.json -> PUT /api/books/1
- 09_put_borrower_1.json -> PUT /api/borrowers/1

Extra data files:
- 10_extra_authors.json
- 11_extra_categories.json
- 12_extra_books.json
- 13_extra_borrowers.json

For GET and DELETE endpoints, you usually do not need a JSON body.
Examples:
- GET /api/authors
- GET /api/authors/1
- DELETE /api/books/4
