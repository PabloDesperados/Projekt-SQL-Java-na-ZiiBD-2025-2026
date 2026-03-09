package pl.edu.sqljava.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import pl.edu.sqljava.models.Book;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class BookRepository {
    private final JdbcTemplate jdbc;
    private final RowMapper<Book> mapper = new RowMapper<Book>() {
        @Override
        public Book mapRow(ResultSet rs, int rowNum) throws SQLException {
            Book b = new Book();
            b.setId(rs.getInt(1));
            b.setTytul(rs.getString(2));
            b.setRokWydania(rs.getObject(3, Integer.class));
            b.setIdAutora(rs.getObject(4, Integer.class));
            return b;
        }
    };

    public BookRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void insert(Book b) {
        String sql = "INSERT INTO ksiazki (id_ksiazki, tytul, rok_wydania, id_autora) VALUES (?, ?, ?, ?)";
        jdbc.update(sql, b.getId(), b.getTytul(), b.getRokWydania(), b.getIdAutora());
    }

    public boolean deleteById(int id) {
        String sql = "DELETE FROM ksiazki WHERE id_ksiazki = ?";
        return jdbc.update(sql, id) > 0;
    }

    public Book findById(int id) {
        String sql = "SELECT id_ksiazki, tytul, rok_wydania, id_autora FROM ksiazki WHERE id_ksiazki = ?";
        List<Book> list = jdbc.query(sql, mapper, id);
        return list.isEmpty() ? null : list.get(0);
    }

    public List<Book> findAll() {
        String sql = "SELECT id_ksiazki, tytul, rok_wydania, id_autora FROM ksiazki";
        return jdbc.query(sql, mapper);
    }
}
