import Marketingdigital.SuscripcionDigital;

void main() {
    //SuscripcionDigital(String nombreCliente, String plan, double costoMensueal, int mesesSuscrito)
    SuscripcionDigital cliente_1 = new SuscripcionDigital("juan", "anual", 20.1, 3);
    cliente_1.calcularTotalPagado();
    cliente_1.evaluarRentabilidad();
    cliente_1.mostrarResumen();
}

