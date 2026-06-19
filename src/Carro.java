import java.util.ArrayList;
import java.util.List;

public class Carro {

    String modelo;
    int ano;
    double km;
    double kmTrocaOleo;
    List<String> servicos = new ArrayList<>();

    public Carro(String modelo, int ano, double km) {

        this.modelo = modelo;

        this.ano = ano;

        this.km = km;

        this.kmTrocaOleo = km;
    }


public void registrarRole(double kmPercorridos){

        this.km += kmPercorridos;

    }
    public void agendarServico(String servico){

        servicos.add(servico);

    }
    public void exibirStatus() {
        System.out.println("=== Status do Carro ===");

        System.out.println("Modelo: " + modelo);

        System.out.println("Ano: " + ano);

        System.out.println("KM: " + km);

        System.out.println("Serviços: " + servicos);

    }
}
