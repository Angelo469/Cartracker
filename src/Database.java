import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Database {

    private static final String URL = "jdbc:mysql://localhost:3306/cartracker";
    private static final String USER = "root";
    private static final String PASSWORD = "Angolo10";

    public static Connection conectar() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void inicializar() throws Exception {
        Connection conn = conectar();
        Statement stmt = conn.createStatement();
        stmt.execute("""
                CREATE TABLE IF NOT EXISTS carros (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    modelo VARCHAR(250),
                    ano INT,
                    km-atual DOUBLE NOT NULL,
                    siatuaco VARCHAR(50) DEFAULT "regular",
                    servicos_agendados TEXT                 
                    )
                """);
        conn.close();
    }
}
