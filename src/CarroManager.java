import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CarroManager {
    private static Carro carro;

    public static void setCarro(Carro c) { carro = c; }

    public static Carro getCarro() { return carro; }

    public static void salvar(Carro c) throws Exception {
        Connection conn = Database.conectar();
        PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO carros (modelo, ano, km_atual) VALUES (?, ?, ?)"
        );
        stmt.setString(1, c.modelo);
        stmt.setInt(2, c.ano);
        stmt.setDouble(3, c.km);
        stmt.executeUpdate();
        conn.close();
    }

    public static void atualizarKm(Carro c) throws Exception {
        Connection conn = Database.conectar();
        PreparedStatement stmt = conn.prepareStatement(
                "UPDATE carros SET km_atual = ? ORDER BY id DESC LIMIT 1"
        );
        stmt.setDouble(1, c.km);
        stmt.executeUpdate();
        conn.close();
    }

    public static Carro carregar() throws Exception {
        Connection conn = Database.conectar();
        ResultSet rs = conn.createStatement().executeQuery(
                "SELECT * FROM carros ORDER BY id DESC LIMIT 1"
        );
        if (rs.next()) {
            return new Carro(rs.getString("modelo"), rs.getInt("ano"), rs.getDouble("km_atual"));
        }
        conn.close();
        return null;
    }
}
