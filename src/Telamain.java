import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;



public class Telamain extends Application {
    public static void main(String[] args) {
        launch(args);
    }


    @Override
    public void start(Stage stage) {

        try {
            Database.inicializar();
            Carro c = CarroManager.carregar();
            if (c != null) CarroManager.setCarro(c);
        } catch (Exception e) {
            e.printStackTrace();
        }


        VBox root = new VBox(15);
        root.getStylesheets().add(getClass().getResource("estilo.css").toExternalForm());
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);

        Label titulo = new Label("CarTraCker");

        Button btnCadastrar = new Button("Cadastrar Carro");
        Button btnRole = new Button("Registrar Rolê");
        Button btnServico = new Button("Agendar serviço");
        Button btnStatus = new Button("Ver status");

        btnCadastrar.setOnAction(e -> TelaCadastro.abrir());
        btnRole.setOnAction(e -> TelaRole.abrir());
        btnServico.setOnAction(e -> TelaServico.abrir());
        btnStatus.setOnAction(e -> TelaStatus.abrir());


        root.getChildren().addAll(titulo, btnCadastrar, btnRole, btnServico, btnStatus);
        stage.setScene(new Scene(root, 400, 350));
        stage.setTitle("CarTraCker");
        stage.show();


    }
}