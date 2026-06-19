import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class TelaCadastro {

 public static void abrir() {
     Stage stage = new Stage();
     VBox root = new VBox(10);
     root.getStylesheets().add(TelaCadastro.class.getResource("estilo.css").toExternalForm());
     root.setPadding(new Insets(20));
     root.setAlignment(Pos.CENTER);

     TextField campoModelo = new TextField();
     campoModelo.setPromptText("Modelo do carro");

     TextField campoAno = new TextField();
     campoAno.setPromptText("Ano");

     TextField campokm = new TextField();
     campokm.setPromptText("KM inicial");

    Button btnCadastrar = new Button("Cadastrar Carro");
    Label labelFeedback = new Label("");

    btnCadastrar.setOnAction(e -> {
        try{
           String modelo = campoModelo.getText();
           int ano = Integer.parseInt(campoAno.getText());
           double km = Double.parseDouble(campokm.getText());
           Carro c = new Carro(modelo, ano, km);
           CarroManager.setCarro(c);
           CarroManager.salvar(c);
           labelFeedback.setText("Carro cadastrado com sucesso!");
        } catch (Exception ex) {
            labelFeedback.setText("Erro: " + ex.getMessage());
        }


    });
    root.getChildren().addAll(campoModelo, campoAno, campokm, btnCadastrar, labelFeedback);
    stage.setScene(new Scene(root, 400, 400));
    stage.setTitle("Cadastrar carro");
    stage.show();


 }
 }
