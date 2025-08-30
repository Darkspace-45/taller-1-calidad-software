package java.estructurales;

public interface Target {
    void request();

    public class Adaptee {
        public void specificRequest() {
            System.out.println("Ejecutando solicitud específica...");
        }
    }

    public class Adapter implements Target {
        private Adaptee adaptee;

        public Adapter(Adaptee adaptee) {
            this.adaptee = adaptee;
        }

        @Override
        public void request() {
            adaptee.specificRequest();
        }
    }

    public class Main {
        public static void main(String[] args) {
            Adaptee adaptee = new Adaptee();
            Target target = new Adapter(adaptee);
            target.request();
        }
    }
}
