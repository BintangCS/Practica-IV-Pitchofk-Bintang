package dao;
import java.sql.*;
import java.util.*;
import entidades.Review;

public abstract class ReviewDAO extends DAOAbstracto<Review, Integer> {

    public ReviewDAO(Connection conn) { super(conn); }

    @Override
    public Optional<Review> mostrarPorID(Integer id) throws SQLException {
        String sql = "SELECT rewiewid, title, artist_id, score, pub_date, best_new_music FROM review WHERE rewiewid=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Review r = mapRow(rs);
                    return Optional.of(r);
                }
                return Optional.empty();
            }
        }
    }

    @Override
    public List<Review> mostrarTodos() throws SQLException {
        List<Review> list = new ArrayList<>();
        String sql = "SELECT rewiewid, title, artist_id, score, pub_date, best_new_music FROM review";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    @Override
    public void insertar(Review entity) throws SQLException {
        String sql = "INSERT INTO review (title, artist, score, pub_date, best_new_music) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entity.getTitle());
            ps.setString(2, entity.getArtist());
            ps.setDouble(3, entity.getScore());
            ps.setString(4, entity.getPub_date());
            ps.setInt(5, entity.getBest_new_music());
            ps.executeUpdate();
        }
    }

    @Override
    public void modificar(Review entity) throws SQLException {
        String sql = "UPDATE review SET title=?, artist=?, score=?, pub_date=?, best_new_music=? WHERE rewiewid=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entity.getTitle());
            ps.setString(2, entity.getArtist());
            ps.setDouble(3, entity.getScore());
            ps.setString(4, entity.getPub_date());
            ps.setInt(5, entity.getBest_new_music());
            ps.setInt(6, entity.getRewiewid());
            ps.executeUpdate();
        }
    }

    @Override
    public void borrar(Integer id) throws SQLException {
        String sql = "DELETE FROM review WHERE rewiewid=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Review mapRow(ResultSet rs) throws SQLException {
        return new Review(
                rs.getInt("rewiewid"),
                rs.getString("title"),
                rs.getString("artist"),
                rs.getDouble("score"),
                rs.getString("pub_date"),
                rs.getBoolean("best_new_music")
        );
    }
}
