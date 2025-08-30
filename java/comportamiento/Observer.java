package java.comportamiento;

import java.util.ArrayList;
import java.util.List;

public interface Observer {
    void update(String mensaje);

    public class Sujeto {
        private List<Observer> observers = new ArrayList<>();

        public void addObserver(Observer observer) {
            observers.add(observer);
        }

        public void removeObserver(Observer observer) {
            observers.remove(observer);
        }

        public void notificarObservers(String mensaje) {
            for (Observer observer : observers) {
                observer.update(mensaje);
            }
        }
    }

    public class ObserverImpl implements Observer {
        @Override
        public void update(String mensaje) {
            System.out.println("Recibido mensaje: " + mensaje);
        }
    }

    public class Main {
        public static void main(String[] args) {
            Sujeto sujeto = new Sujeto();
            Observer observer = new ObserverImpl();
            sujeto.addObserver(observer);
            sujeto.notificarObservers("Hola, mundo!");
        }
    }
}
