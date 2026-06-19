import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

 public class TelaRole {

    public static void abrir() {
        Stage stage = new Stage();
        VBox root = new VBox(10);
        root.getStylesheets().add(TelaRole.class.getResource("estilo.css").toExternalForm());
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        TextField campokm = new TextField();
        campokm.setPromptText("KM Percorridos");

        Button btnRegistrar = new Button("Registrar Rolê");
        Label labelFeedback = new Label("");

        btnRegistrar.setOnAction(e -> {
            try {
                Carro c = CarroManager.getCarro();
                if (c == null) {
                    labelFeedback.setText("Nenhum Carro Cadastrado!");
                    return;
                }
                double km = Double.parseDouble(campokm.getText());
                c.registrarRole(km);
                CarroManager.atualizarKm(c);
                labelFeedback.setText("Rolê registrado com sucesso!!");

            } catch (Exception ex) {
                labelFeedback.setText("Erro: " + ex.getMessage());
            }


        });

        root.getChildren().addAll(campokm, btnRegistrar, labelFeedback);
        stage.setScene(new Scene(root, 300, 200));
        stage.setTitle("cadastrar carro");
        stage.show();


    }
    }


