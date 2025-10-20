
import java.util.Scanner;

public class Veiculo {
    // Atributos privados
    private String placa;
    private String marca;
    private String modelo;
    private int ano;
    private double valor;

    // Getters e Setters
    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    // Metodo para calcular o IPVA (4% do valor do veículo)
    public double calcularIpva() {
        return valor * 0.04;
    }

    // Metodo principal para executar o programa
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Veiculo v = new Veiculo();

        // Entrada de dados do usuário
        System.out.print("Digite a placa do veículo: ");
        v.setPlaca(entrada.nextLine());

        System.out.print("Digite a marca do veículo: ");
        v.setMarca(entrada.nextLine());

        System.out.print("Digite o modelo do veículo: ");
        v.setModelo(entrada.nextLine());

        System.out.print("Digite o ano do veículo: ");
        v.setAno(entrada.nextInt());

        System.out.print("Digite o valor do veículo: ");
        v.setValor(entrada.nextDouble());

        // Exibe as informações e o IPVA calculado
        System.out.println("\n===== Dados do Veículo =====");
        System.out.println("Placa: " + v.getPlaca());
        System.out.println("Marca: " + v.getMarca());
        System.out.println("Modelo: " + v.getModelo());
        System.out.println("Ano: " + v.getAno());
        System.out.println("Valor: R$ " + v.getValor());
        System.out.println("IPVA (4%): R$ " + v.calcularIpva());

        entrada.close();
    }
}



