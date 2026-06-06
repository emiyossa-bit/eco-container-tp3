package ecocontainer;

public class ContainerOficina extends Container {

    public ContainerOficina(int idContainer, String numero, double tamano, String estado, String ubicacionActual) {
        super(idContainer, numero, "oficina", tamano, estado, ubicacionActual);
    }

    @Override
    public String obtenerDescripcionUso() {
        return "Container acondicionado para ser utilizado como oficina.";
    }
}