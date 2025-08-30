package java.comportamiento;

public interface Strategy {
    void ejecutar();

    public class EstrategiaA implements Strategy {
        @Override
        public void ejecutar() {
            System.out.println("Ejecutando estrategia A...");
        }
    }

    public class EstrategiaB implements Strategy {
        @Override
        public void ejecutar() {
            System.out.println("Ejecutando estrategia B...");
        }
    }

    public class Contexto {
        private Strategy strategy;

        public Contexto(Strategy strategy) {
            this.strategy = strategy;
        }

        public void ejecutar() {
            strategy.ejecutar();
        }
    }

    public class Main {
    public static void main(String[] args) {
        Contexto contexto = new Contexto(new EstrategiaA());
        contexto.ejecutar();

        contexto = new Contexto(new EstrategiaB());
        contexto.ejecutar();
    }
}
}
