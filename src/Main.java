//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Dispositivo laptop = new Dispositivo(
                "Laptop de José",
                "Dell XPS 13",
                "00:1A:2B:3C:4D:5E",
                "Dell Inc."
        );

        laptop.mostrarInfo();
    }
}