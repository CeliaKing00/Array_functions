package services.impl;

import config.ConnexionDB;
import entities.Book;
import entities.Category;
import services.IBook;

import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookImpl implements IBook {
    private ConnexionDB db = new ConnexionDB();
    private ResultSet rs;
    private int ok;

    @Override
    public int create(Book book) {
        String sql = "INSERT INTO book (title, author, isbn, count_pages, publication_year, category_id, state, created_at, updated_at) VALUES (?,?,?,?,?,?,?,?,?)";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, book.getTitle());
            db.getPstm().setString(2, book.getAuthor());
            db.getPstm().setString(3, book.getIsbn());
            db.getPstm().setInt(4, book.getCountPages());
            db.getPstm().setInt(5, book.getPublicationYear());
            db.getPstm().setInt(6, book.getCategory().getId());
            db.getPstm().setBoolean(7, true);
            db.getPstm().setObject(8, LocalDateTime.now());
            db.getPstm().setObject(9, null);
            ok = db.executeMaj();
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ok;
    }

    @Override
    public int update(Book book) {
        String sql = "UPDATE book SET title=?, author=?, isbn=?, count_pages=?, publication_year=?, category_id=?, state=?, updated_at=? WHERE id=?";
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, book.getTitle());
            db.getPstm().setString(2, book.getAuthor());
            db.getPstm().setString(3, book.getIsbn());
            db.getPstm().setInt(4, book.getCountPages());
            db.getPstm().setInt(5, book.getPublicationYear());
            db.getPstm().setInt(6, book.getCategory().getId());
            db.getPstm().setBoolean(7, book.isState());
            db.getPstm().setObject(8, LocalDateTime.now());
            db.getPstm().setInt(9, book.getId());
            ok = db.executeMaj();
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ok;
    }

    @Override
    public int delete(int id) {
        String sql = "DELETE FROM book WHERE id=?";
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            ok = db.executeMaj();
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ok;
    }

    @Override
    public List<Book> getAll() {
        String sql = "SELECT b.*, c.id as category_id, c.name as category_name, c.state as category_state, c.created_at as category_created, c.updated_at as category_updated " +
                "FROM book b JOIN category c ON b.category_id = c.id ORDER BY b.title ASC";
        List<Book> books = new ArrayList<>();
        try {
            db.initPrepar(sql);
            rs = db.executeSelect();
            while (rs.next()) {
                Category category = new Category(
                        rs.getInt("category_id"),
                        rs.getObject("category_created", LocalDateTime.class),
                        rs.getObject("category_updated", LocalDateTime.class),
                        rs.getString("category_name"),
                        rs.getBoolean("category_state")
                );

                Book book = new Book(
                        rs.getInt("id"),
                        rs.getObject("created_at", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getInt("count_pages"),
                        rs.getInt("publication_year"),
                        category
                );
                books.add(book);
            }
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return books;
    }

    @Override
    public Book get(int id) {
        String sql = "SELECT b.*, c.id as category_id, c.name as category_name, c.state as category_state, c.created_at as category_created, c.updated_at as category_updated " +
                "FROM book b JOIN category c ON b.category_id = c.id WHERE b.id=?";
        Book book = null;
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            rs = db.executeSelect();
            if (rs.next()) {
                Category category = new Category(
                        rs.getInt("category_id"),
                        rs.getObject("category_created", LocalDateTime.class),
                        rs.getObject("category_updated", LocalDateTime.class),
                        rs.getString("category_name"),
                        rs.getBoolean("category_state")
                );

                book = new Book(
                        rs.getInt("id"),
                        rs.getObject("created_at", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getInt("count_pages"),
                        rs.getInt("publication_year"),
                        category
                );
            }
            db.closeConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return book;
    }

    @Override
    public List<Book> getAllByAuthor(String author) {
        return List.of();
    }

    @Override
    public List<Book> getAllByCategory(String Category) {
        return List.of();
    }

    @Override
    public List<Book> getAllByPublicationYear(int year) {
        return List.of();
    }
}
