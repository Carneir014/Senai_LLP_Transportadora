public class Aviao extends VeiculoAereo {
    private double capacidadeCarga;
    private double mtow;

    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public void setCapacidadeCarga(double capacidadeCarga) {
        this.capacidadeCarga = capacidadeCarga;
    }

    public double getMtow() {
        return mtow;
    }

    public void setMtow(double mtow) {
        this.mtow = mtow;
    }

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        final double PRECO_QUEROSENE = 9.99;
        return ((peso * peso) * (altura * largura)) * (distancia * PRECO_QUEROSENE);
    }
}
