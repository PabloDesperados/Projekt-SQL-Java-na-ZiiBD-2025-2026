package pl.edu.sqljava.dao;

import pl.edu.sqljava.models.Loan;
import pl.edu.sqljava.OracleConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoanDao {
    public void insert(Loan l) throws SQLException {
        String sql = "INSERT INTO wypozyczenia (id_wypozyczenia, id_czytelnika, id_ksiazki, data_wypozyczenia, data_zwrotu) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, l.getId());
            ps.setInt(2, l.getIdCzytelnika());
            ps.setInt(3, l.getIdKsiazki());
            if (l.getDataWypozyczenia() != null) ps.setDate(4, l.getDataWypozyczenia()); else ps.setNull(4, Types.DATE);
            if (l.getDataZwrotu() != null) ps.setDate(5, l.getDataZwrotu()); else ps.setNull(5, Types.DATE);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    public boolean deleteById(int id) throws SQLException {
        String sql = "DELETE FROM wypozyczenia WHERE id_wypozyczenia = ?";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    public Loan findById(int id) throws SQLException {
        String sql = "SELECT id_wypozyczenia, id_czytelnika, id_ksiazki, data_wypozyczenia, data_zwrotu FROM wypozyczenia WHERE id_wypozyczenia = ?";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Loan l = new Loan();
                    l.setId(rs.getInt(1));
                    l.setIdCzytelnika(rs.getInt(2));
                    l.setIdKsiazki(rs.getInt(3));
                    l.setDataWypozyczenia(rs.getDate(4));
                    l.setDataZwrotu(rs.getDate(5));
                    return l;
                }
                return null;
            }
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    public List<Loan> findAll() throws SQLException {
        String sql = "SELECT id_wypozyczenia, id_czytelnika, id_ksiazki, data_wypozyczenia, data_zwrotu FROM wypozyczenia";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            List<Loan> res = new ArrayList<>();
            while (rs.next()) {
                Loan l = new Loan();
                l.setId(rs.getInt(1));
                l.setIdCzytelnika(rs.getInt(2));
                l.setIdKsiazki(rs.getInt(3));
                l.setDataWypozyczenia(rs.getDate(4));
                l.setDataZwrotu(rs.getDate(5));
                res.add(l);
            }
            return res;
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }
}
