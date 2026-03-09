package pl.edu.sqljava.dao;

import pl.edu.sqljava.models.Reader;
import pl.edu.sqljava.OracleConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReaderDao {
    public void insert(Reader r) throws SQLException {
        String sql = "INSERT INTO czytelnicy (id_czytelnika, imie, nazwisko, email) VALUES (?, ?, ?, ?)";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, r.getId());
            ps.setString(2, r.getImie());
            ps.setString(3, r.getNazwisko());
            ps.setString(4, r.getEmail());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    public boolean deleteById(int id) throws SQLException {
        String sql = "DELETE FROM czytelnicy WHERE id_czytelnika = ?";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    public Reader findById(int id) throws SQLException {
        String sql = "SELECT id_czytelnika, imie, nazwisko, email, data_rejestracji FROM czytelnicy WHERE id_czytelnika = ?";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Reader r = new Reader();
                    r.setId(rs.getInt(1));
                    r.setImie(rs.getString(2));
                    r.setNazwisko(rs.getString(3));
                    r.setEmail(rs.getString(4));
                    r.setDataRejestracji(rs.getDate(5));
                    return r;
                }
                return null;
            }
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    public List<Reader> findByName(String query) throws SQLException {
        String sql = "SELECT id_czytelnika, imie, nazwisko, email, data_rejestracji FROM czytelnicy WHERE LOWER(imie) LIKE ? OR LOWER(nazwisko) LIKE ?";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            String q = "%" + query.toLowerCase() + "%";
            ps.setString(1, q);
            ps.setString(2, q);
            try (ResultSet rs = ps.executeQuery()) {
                List<Reader> res = new ArrayList<>();
                while (rs.next()) {
                    Reader r = new Reader();
                    r.setId(rs.getInt(1));
                    r.setImie(rs.getString(2));
                    r.setNazwisko(rs.getString(3));
                    r.setEmail(rs.getString(4));
                    r.setDataRejestracji(rs.getDate(5));
                    res.add(r);
                }
                return res;
            }
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    public List<Reader> findAll() throws SQLException {
        String sql = "SELECT id_czytelnika, imie, nazwisko, email, data_rejestracji FROM czytelnicy";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            List<Reader> res = new ArrayList<>();
            while (rs.next()) {
                Reader r = new Reader();
                r.setId(rs.getInt(1));
                r.setImie(rs.getString(2));
                r.setNazwisko(rs.getString(3));
                r.setEmail(rs.getString(4));
                r.setDataRejestracji(rs.getDate(5));
                res.add(r);
            }
            return res;
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }
}
