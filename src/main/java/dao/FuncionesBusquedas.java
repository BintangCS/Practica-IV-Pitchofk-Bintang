package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FuncionesBusquedas {

    public List<String> getDiscosRockMetal(Connection conexion) throws SQLException {
        String sql = """
        SELECT r.title, a.artist AS artist, r.score, r.pub_date
        FROM reviews r
        JOIN artists a ON r.reviewid = a.reviewid
        WHERE LOWER(a.artist) LIKE '%rock%'
           OR LOWER(a.artist) LIKE '%metal%'
    """;

        List<String> results = new ArrayList<>();
        try (ResultSet rs = ejecutarConsulta(conexion, sql)) {
            while (rs.next()) {
                results.add(String.format("%s - %s | %.1f | %s",
                        rs.getString("title"),
                        rs.getString("artist"),
                        rs.getDouble("score"),
                        rs.getString("pub_date")));
            }
        }
        return results;
    }

    public List<String> getArtistasMejorMusicaNueva(Connection conexion) throws SQLException {
        String sql = """
        SELECT DISTINCT a.artist
        FROM artists a
        JOIN reviews r ON r.reviewid = a.reviewid
        WHERE r.best_new_music = 1
    """;

        List<String> list = new ArrayList<>();
        try (ResultSet rs = ejecutarConsulta(conexion, sql)) {
            while (rs.next()) {
                list.add(rs.getString("artist"));
            }
        }
        return list;
    }

    public List<String> getDiscosDebajoMedia(Connection conexion) throws SQLException {
        String sql = """
        SELECT r.title, a.artist AS artist, r.score
        FROM reviews r
        JOIN artists a ON r.reviewid = a.reviewid
        WHERE r.score < (SELECT AVG(score) FROM reviews)
    """;
        List<String> result = new ArrayList<>();
        try (ResultSet rs = ejecutarConsulta(conexion, sql)) {
            while (rs.next()) {
                result.add(String.format("%s - %s: %.2f",
                        rs.getString("title"),
                        rs.getString("artist"),
                        rs.getDouble("score")));
            }
        }
        return result;
    }

    public List<String> getEstadisticasArtista(Connection conexion) throws SQLException {
        String sql = """
        SELECT a.artist AS artist,
               COUNT(r.reviewid) AS total_albums,
               MAX(r.score) AS max_score,
               MIN(r.score) AS min_score
        FROM reviews r
        JOIN artists a ON r.reviewid = a.reviewid
        GROUP BY a.artist
        ORDER BY total_albums DESC
    """;
        List<String> list = new ArrayList<>();
        try (ResultSet rs = ejecutarConsulta(conexion, sql)) {
            while (rs.next()) {
                list.add(String.format("%s | %d albums | max %.1f | min %.1f",
                        rs.getString("artist"),
                        rs.getInt("total_albums"),
                        rs.getDouble("max_score"),
                        rs.getDouble("min_score")));
            }
        }
        return list;
    }

    public List<String> getDiscosPorMesAño(Connection conexion) throws SQLException {
        String sql = """
        SELECT pub_year AS year,
               pub_month AS month,
               COUNT(*) AS total
        FROM reviews
        GROUP BY pub_year, pub_month
        ORDER BY pub_year, pub_month
    """;
        List<String> list = new ArrayList<>();
        try (ResultSet rs = ejecutarConsulta(conexion, sql)) {
            while (rs.next()) {
                list.add(String.format("%d-%02d : %d discos",
                        rs.getInt("year"),
                        rs.getInt("month"),
                        rs.getInt("total")));
            }
        }
        return list;
    }

    private ResultSet ejecutarConsulta(Connection conexion, String sql) throws SQLException {
        PreparedStatement ps = conexion.prepareStatement(sql);
        return ps.executeQuery();
    }
}
