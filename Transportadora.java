import java.util.Scanner;

public class Transportadora {

    public static double calcularFrete(Transporte transporte, double peso, double altura, double largura, double distancia) {
        return transporte.calcularFrete(peso, altura, largura, distancia);
    }

    public static double lerDouble(Scanner ler, String mensagem) {
        System.out.print(mensagem);
        String valorDigitado = ler.next().replace(",", ".");
        return Double.parseDouble(valorDigitado);
    }

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("          SISTEMA TRANSPORTADORA        ");
        System.out.println("========================================");

        double peso = lerDouble(ler, "Digite o peso da encomenda: ");
        double altura = lerDouble(ler, "Digite a altura da encomenda: ");
        double largura = lerDouble(ler, "Digite a largura da encomenda: ");
        double distancia = lerDouble(ler, "Digite a distancia do frete: ");

        Caminhao caminhao = new Caminhao();
        caminhao.setMarca("Volvo");
        caminhao.setModelo("FH");
        caminhao.setAnoFabricacao(2024);
        caminhao.setPropulsao("Diesel");
        caminhao.setQtdeRodas(10);
        caminhao.setQtdePortas(2);
        caminhao.setPlaca("ABC-1234");
        caminhao.setChassi("CHASSI-CAMINHAO-001");
        caminhao.setQtdeEixos(3);
        caminhao.setCapacidade(25000);
        caminhao.setCarroceria("Bau");

        Aviao aviao = new Aviao();
        aviao.setMarca("Boeing");
        aviao.setModelo("737 Cargo");
        aviao.setAnoFabricacao(2020);
        aviao.setPropulsao("Querosene de aviacao");
        aviao.setRegistroAeronauticoBrasileiro("RAB-12345");
        aviao.setQtdeMotores(2);
        aviao.setCapacidadeCarga(23000);
        aviao.setMtow(79000);

        PortaContainer portaContainer = new PortaContainer();
        portaContainer.setMarca("Maersk");
        portaContainer.setModelo("ULCV");
        portaContainer.setAnoFabricacao(2019);
        portaContainer.setPropulsao("Motor naval");
        portaContainer.setRegistroMarinha("MAR-98765");
        portaContainer.setBocaLargura(59);
        portaContainer.setCaladoAereoAltura(16);
        portaContainer.setCapacidadeCargaTEU(18000);
        portaContainer.setCategoria("Ultra Large Container Vessel");

        double freteCaminhao = calcularFrete(caminhao, peso, altura, largura, distancia);
        double freteAviao = calcularFrete(aviao, peso, altura, largura, distancia);
        double fretePortaContainer = calcularFrete(portaContainer, peso, altura, largura, distancia);

        System.out.println();
        System.out.println("+----------------+----------------+");
        System.out.println("| Transporte     | Frete          |");
        System.out.println("+----------------+----------------+");
        System.out.printf("| %-14s | R$ %10.2f |%n", "Caminhao", freteCaminhao);
        System.out.printf("| %-14s | R$ %10.2f |%n", "Aviao", freteAviao);
        System.out.printf("| %-14s | R$ %10.2f |%n", "PortaContainer", fretePortaContainer);
        System.out.println("+----------------+----------------+");

        ler.close();
    }
}
