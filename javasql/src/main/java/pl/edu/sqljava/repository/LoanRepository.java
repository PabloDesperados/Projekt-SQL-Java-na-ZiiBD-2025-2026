package pl.edu.sqljava.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import pl.edu.sqljava.models.Loan;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class LoanRepository {
    private final JdbcTemplate jdbc;
    private final RowMapper<Loan> mapper = new RowMapper<Loan>() {
        @Override
        public Loan mapRow(ResultSet rs, int rowNum) throws SQLException {
            Loan l = new Loan();
            l.setId(rs.getInt(1));
            l.setIdCzytelnika(rs.getInt(2));
            l.setIdKsiazki(rs.getInt(3));
            l.setDataWypozyczenia(rs.getDate(4));
            l.setDataZwrotu(rs.getDate(5));
            return l;
        }
    };

    public LoanRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void insert(Loan l) {
        String sql = "INSERT INTO wypozyczenia (id_wypozyczenia, id_czytelnika, id_ksiazki, data_wypozyczenia, data_zwrotu) VALUES (?, ?, ?, ?, ?)";
        jdbc.update(sql, l.getId(), l.getIdCzytelnika(), l.getIdKsiazki(), l.getDataWypozyczenia(), l.getDataZwrotu());
    }

    public boolean deleteById(int id) {
        String sql = "DELETE FROM wypozyczenia WHERE id_wypozyczenia = ?";
        return jdbc.update(sql, id) > 0;
    }

    public Loan findById(int id) {
        String sql = "SELECT id_wypozyczenia, id_czytelnika, id_ksiazki, data_wypozyczenia, data_zwrotu FROM wypozyczenia WHERE id_wypozyczenia = ?";
        List<Loan> list = jdbc.query(sql, mapper, id);
        return list.isEmpty() ? null : list.get(0);
    }

    public List<Loan> findAll() {
        String sql = "SELECT id_wypozyczenia, id_czytelnika, id_ksiazki, data_wypozyczenia, data_zwrotu FROM wypozyczenia";
        return jdbc.query(sql, mapper);
    }
}
