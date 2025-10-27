package dao;
import java.sql.*;
import java.util.*;
import entidades.Artist;

public class ArtistDAO extends DAOAbstracto<Artist, Integer> {

    public ArtistDAO(Connection conn) { super(conn); }

    @Override
    public Optional<Artist> mostrarPorID(Integer id) throws SQLException {
        String sql = "SELECT reviewid, artist FROM artist WHERE reviewid = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Artist artista = new Artist(rs.getInt("reviewid"), rs.getString("artist"));
                    return Optional.of(artista);
                }
                return Optional.empty();
            }
        }
    }

    @Override
    public List<Artist> mostrarTodos() throws SQLException {
        List<Artist> list = new ArrayList<>();
        String sql = "SELECT reviewid, artist FROM artist";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Artist(rs.getInt("reviewid"), rs.getString("artist")));
            }
        }
        return list;
    }

    @Override
    public void insertar(Artist entity) throws SQLException {
        String sql = "INSERT INTO artist (name) VALUES (?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entity.getArtist());
            ps.executeUpdate();
        }
    }

    @Override
    public void modificar(Artist entity) throws SQLException {
        String sql = "UPDATE artist SET artist=? WHERE reviewid=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entity.getArtist());
            ps.setInt(2, entity.getReviewid());
            ps.executeUpdate();
        }
    }

    @Override
    public void borrar(Integer id) throws SQLException {
        String sql = "DELETE FROM artist WHERE reviewid=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
