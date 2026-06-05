public abstract class VeiculoFluvial extends Veiculo {
    private String registroMarinha;
    private double bocaLargura;
    private double caladoAereoAltura;

    public String getRegistroMarinha() {
        return registroMarinha;
    }

    public void setRegistroMarinha(String registroMarinha) {
        this.registroMarinha = registroMarinha;
    }

    public double getBocaLargura() {
        return bocaLargura;
    }

    public void setBocaLargura(double bocaLargura) {
        this.bocaLargura = bocaLargura;
    }

    public double getCaladoAereoAltura() {
        return caladoAereoAltura;
    }

    public void setCaladoAereoAltura(double caladoAereoAltura) {
        this.caladoAereoAltura = caladoAereoAltura;
    }
}
