package Marketingdigital;

public class SuscripcionDigital {
    private String nombreCliente;
    private String plan;
    private double costoMensueal;
    private int mesesSuscrito;

    public SuscripcionDigital(String nombreCliente, String plan, double costoMensueal, int mesesSuscrito) {
        this.nombreCliente = nombreCliente;
        this.plan = plan;
        this.costoMensueal = costoMensueal;
        this.mesesSuscrito = mesesSuscrito;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }

    public double getCostoMensueal() {
        return costoMensueal;
    }

    public void setCostoMensueal(double costoMensueal)
    {
        if (costoMensueal > 0) {
        this.costoMensueal = costoMensueal;}
    }

    public int getMesesSuscrito() {
        return mesesSuscrito;
    }

    public void setMesesSuscrito(int mesesSuscrito) {
        if (mesesSuscrito >=0) {
            this.mesesSuscrito = mesesSuscrito;
        }

    }
    public double calcularTotalPagado(){
        return costoMensueal*mesesSuscrito;
    }

    public String evaluarRentabilidad(){
        if(calcularTotalPagado()>500){
            return "     cliente rentable     ";
        }
        else {
            return "     cliente nuevo a fidelizar   ";

        }

    }
    public void mostrarResumen(){
        System.out.printf(getNombreCliente());
        System.out.printf(getPlan());
        System.out.printf(evaluarRentabilidad());
        double total = calcularTotalPagado();
        System.out.printf(Double.toString(total));
    }

}

