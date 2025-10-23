public class Dispositivo {
    private String nombre;
    private String modelo;
    private direccionMAC direccionMAC;

    public Dispositivo(String nombre, String modelo, String macValor, String macFabricante) {
        this.nombre = nombre;
        this.modelo = modelo;
        // Se crea la DirecciónMAC dentro del Dispositivo
        this.direccionMAC = new direccionMAC(macValor, macFabricante);
    }

    public void mostrarInfo() {
        System.out.println("Dispositivo: " + nombre + " (" + modelo + ")");
        System.out.println("MAC: " + direccionMAC.getValor() + " - " + direccionMAC.getFabricante());
    }

}
