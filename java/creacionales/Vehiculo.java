package java.creacionales;

public abstract class Vehiculo {
    public abstract void arrancar();

    public class Coche extends Vehiculo {
        @Override
        public void arrancar() {
            System.out.println("Arrancando coche...");
        }
    }

    public class Camion extends Vehiculo {
        @Override
        public void arrancar() {
            System.out.println("Arrancando camión...");
        }
    }

    public class Bicicleta extends Vehiculo {
        @Override
        public void arrancar() {
            System.out.println("Arrancando bicicleta...");
        }
    }

    public class VehiculoFactory {
    public static Vehiculo crearVehiculo(String tipo) {
        Vehiculo vehiculo = new Vehiculo() {

            @Override
            public void arrancar() {
                throw new UnsupportedOperationException("Unimplemented method 'arrancar'");
            }};
        if (tipo.equals("coche")) {
            return vehiculo.new Coche();
        } else if (tipo.equals("camion")) {
            return vehiculo.new Camion();
        } else if (tipo.equals("bicicleta")) {
            return vehiculo.new Bicicleta();
        } else {
            return null;
        }
    }
}
}
