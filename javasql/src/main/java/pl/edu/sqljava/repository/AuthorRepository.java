package pl.edu.sqljava.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import pl.edu.sqljava.models.Author;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class AuthorRepository {
    private final JdbcTemplate jdbc;
    private final RowMapper<Author> mapper = new RowMapper<Author>() {
        @Override
        public Author mapRow(ResultSet rs, int rowNum) throws SQLException {
            Author a = new Author();
            a.setId(rs.getInt(1));
            a.setImie(rs.getString(2));
            a.setNazwisko(rs.getString(3));
            return a;
        }
    };

    public AuthorRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void insert(Author a) {
        String sql = "INSERT INTO autorzy (id_autora, imie, nazwisko) VALUES (?, ?, ?)";
        jdbc.update(sql, a.getId(), a.getImie(), a.getNazwisko());
    }

    public boolean deleteById(int id) {
        String sql = "DELETE FROM autorzy WHERE id_autora = ?";
        return jdbc.update(sql, id) > 0;
    }

    public Author findById(int id) {
        String sql = "SELECT id_autora, imie, nazwisko FROM autorzy WHERE id_autora = ?";
        List<Author> list = jdbc.query(sql, mapper, id);
        return list.isEmpty() ? null : list.get(0);
    }

    public List<Author> findAll() {
        String sql = "SELECT id_autora, imie, nazwisko FROM autorzy";
        return jdbc.query(sql, mapper);
    }
}
