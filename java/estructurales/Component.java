package java.estructurales;

import java.util.ArrayList;
import java.util.List;

public abstract class Component {
    public abstract void operation();

    public class Leaf extends Component {
        @Override
        public void operation() {
            System.out.println("Ejecutando operación en hoja...");
        }
    }

    public class Composite extends Component {
        private List<Component> children = new ArrayList<>();

        public void add(Component component) {
            children.add(component);
        }

        public void remove(Component component) {
            children.remove(component);
        }

        @Override
        public void operation() {
            for (Component child : children) {
                child.operation();
            }
        }
    }

    public class Main {
    public static void main(String[] args) {
        Composite composite = new Composite();
        composite.add(new Leaf());
        composite.add(new Leaf());
        composite.operation();
    }
}
}
