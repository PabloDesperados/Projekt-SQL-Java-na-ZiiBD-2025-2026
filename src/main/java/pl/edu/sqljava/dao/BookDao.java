package pl.edu.sqljava.dao;

import pl.edu.sqljava.models.Book;
import pl.edu.sqljava.OracleConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDao {
    public void insert(Book b) throws SQLException {
        String sql = "INSERT INTO ksiazki (id_ksiazki, tytul, rok_wydania, id_autora) VALUES (?, ?, ?, ?)";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, b.getId());
            ps.setString(2, b.getTytul());
            if (b.getRokWydania() != null) ps.setInt(3, b.getRokWydania()); else ps.setNull(3, Types.INTEGER);
            if (b.getIdAutora() != null) ps.setInt(4, b.getIdAutora()); else ps.setNull(4, Types.INTEGER);
            ps.executeUpdate();
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    public boolean deleteById(int id) throws SQLException {
        String sql = "DELETE FROM ksiazki WHERE id_ksiazki = ?";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    public Book findById(int id) throws SQLException {
        String sql = "SELECT id_ksiazki, tytul, rok_wydania, id_autora FROM ksiazki WHERE id_ksiazki = ?";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Book b = new Book();
                    b.setId(rs.getInt(1));
                    b.setTytul(rs.getString(2));
                    int rok = rs.getInt(3);
                    if (!rs.wasNull()) b.setRokWydania(rok);
                    int ida = rs.getInt(4);
                    if (!rs.wasNull()) b.setIdAutora(ida);
                    return b;
                }
                return null;
            }
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }

    public List<Book> findAll() throws SQLException {
        String sql = "SELECT id_ksiazki, tytul, rok_wydania, id_autora FROM ksiazki";
        try (Connection c = OracleConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            List<Book> res = new ArrayList<>();
            while (rs.next()) {
                Book b = new Book();
                b.setId(rs.getInt(1));
                b.setTytul(rs.getString(2));
                int rok = rs.getInt(3);
                if (!rs.wasNull()) b.setRokWydania(rok);
                int ida = rs.getInt(4);
                if (!rs.wasNull()) b.setIdAutora(ida);
                res.add(b);
            }
            return res;
        } catch (Exception e) {
            throw new SQLException(e);
        }
    }
}
