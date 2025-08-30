package java.creacionales;


public class ConexionBD {
    private static ConexionBD instancia;

    private ConexionBD() {
    }

    public static ConexionBD getInstancia() {
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    public void conectar() {
        System.out.println("Conectando a la base de datos...");
    }

    public void desconectar() {
        System.out.println("Desconectando de la base de datos...");
    }

    public class Main {
        public static void main(String[] args) {
            ConexionBD conexion1 = ConexionBD.getInstancia();
            ConexionBD conexion2 = ConexionBD.getInstancia();

            System.out.println(conexion1 == conexion2); // true

            conexion1.conectar();
            conexion2.desconectar();
        }
    }

}
