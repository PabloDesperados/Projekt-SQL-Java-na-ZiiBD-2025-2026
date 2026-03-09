package main.java.pl.edu.sqljava.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import pl.edu.sqljava.models.Reader;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ReaderRepository {
    private final JdbcTemplate jdbc;
    private final RowMapper<Reader> mapper = new RowMapper<Reader>() {
        @Override
        public Reader mapRow(ResultSet rs, int rowNum) throws SQLException {
            Reader r = new Reader();
            r.setId(rs.getInt(1));
            r.setImie(rs.getString(2));
            r.setNazwisko(rs.getString(3));
            r.setEmail(rs.getString(4));
            r.setDataRejestracji(rs.getDate(5));
            return r;
        }
    };

    public ReaderRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void insert(Reader r) {
        String sql = "INSERT INTO czytelnicy (id_czytelnika, imie, nazwisko, email) VALUES (?, ?, ?, ?)";
        jdbc.update(sql, r.getId(), r.getImie(), r.getNazwisko(), r.getEmail());
    }

    public boolean deleteById(int id) {
        String sql = "DELETE FROM czytelnicy WHERE id_czytelnika = ?";
        return jdbc.update(sql, id) > 0;
    }

    public Reader findById(int id) {
        String sql = "SELECT id_czytelnika, imie, nazwisko, email, data_rejestracji FROM czytelnicy WHERE id_czytelnika = ?";
        List<Reader> list = jdbc.query(sql, mapper, id);
        return list.isEmpty() ? null : list.get(0);
    }

    public List<Reader> findByName(String query) {
        String sql = "SELECT id_czytelnika, imie, nazwisko, email, data_rejestracji FROM czytelnicy WHERE LOWER(imie) LIKE ? OR LOWER(nazwisko) LIKE ?";
        String q = "%" + query.toLowerCase() + "%";
        return jdbc.query(sql, mapper, q, q);
    }

    public List<Reader> findAll() {
        String sql = "SELECT id_czytelnika, imie, nazwisko, email, data_rejestracji FROM czytelnicy";
        return jdbc.query(sql, mapper);
    }
}
