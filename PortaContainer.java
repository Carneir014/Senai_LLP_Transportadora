public class PortaContainer extends VeiculoFluvial {
    private double capacidadeCargaTEU;
    private String categoria;

    public double getCapacidadeCargaTEU() {
        return capacidadeCargaTEU;
    }

    public void setCapacidadeCargaTEU(double capacidadeCargaTEU) {
        this.capacidadeCargaTEU = capacidadeCargaTEU;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return peso + ((altura * largura) * distancia);
    }
}
