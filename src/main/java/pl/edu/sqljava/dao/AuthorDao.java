package pl.edu.sqljava.dao;

import pl.edu.sqljava.models.Author;
import pl.edu.sqljava.OracleConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuthorDao {
    public void insert(Author a) throws SQLException {
        String sql = "INSERT INTO autorzy (id_autora, imie, nazwisko) VALUES (?, ?, ?)";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, a.getId());
            ps.setString(2, a.getImie());
            ps.setString(3, a.getNazwisko());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    public boolean deleteById(int id) throws SQLException {
        String sql = "DELETE FROM autorzy WHERE id_autora = ?";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    public Author findById(int id) throws SQLException {
        String sql = "SELECT id_autora, imie, nazwisko FROM autorzy WHERE id_autora = ?";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Author a = new Author();
                    a.setId(rs.getInt(1));
                    a.setImie(rs.getString(2));
                    a.setNazwisko(rs.getString(3));
                    return a;
                }
                return null;
            }
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    public List<Author> findAll() throws SQLException {
        String sql = "SELECT id_autora, imie, nazwisko FROM autorzy";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            List<Author> res = new ArrayList<>();
            while (rs.next()) {
                Author a = new Author();
                a.setId(rs.getInt(1));
                a.setImie(rs.getString(2));
                a.setNazwisko(rs.getString(3));
                res.add(a);
            }
            return res;
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }
}
