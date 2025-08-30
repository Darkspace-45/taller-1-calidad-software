# CREACIONALES

# Singleton

class Configuracion:
    _instancia = None

    def __new__(cls):
        if cls._instancia is None:
            cls._instancia = super(Configuracion, cls).__new__(cls)
        return cls._instancia

    def leer_configuracion(self):
        print("Leyendo configuración...")

    def escribir_configuracion(self):
        print("Escribiendo configuración...")
        
def main():
    config1 = Configuracion()
    config2 = Configuracion()

    print(config1 is config2)  # True

    config1.leer_configuracion()
    config2.escribir_configuracion()

if __name__ == "__main__":
    main()
    

# Factory

class FiguraGeometrica:
    def __init__(self, nombre):
        self.nombre = nombre

    def dibujar(self):
        pass

class Circulo(FiguraGeometrica):
    def __init__(self):
        super().__init__("Círculo")

    def dibujar(self):
        print("Dibujando círculo...")

class Rectangulo(FiguraGeometrica):
    def __init__(self):
        super().__init__("Rectángulo")

    def dibujar(self):
        print("Dibujando rectángulo...")

class Triangulo(FiguraGeometrica):
    def __init__(self):
        super().__init__("Triángulo")

    def dibujar(self):
        print("Dibujando triángulo...")

def crear_figura(tipo):
    if tipo == "circulo":
        return Circulo()
    elif tipo == "rectangulo":
        return Rectangulo()
    elif tipo == "triangulo":
        return Triangulo()
    else:
        return None

def main():
    figura1 = crear_figura("circulo")
    figura2 = crear_figura("rectangulo")
    figura3 = crear_figura("triangulo")

    figura1.dibujar()
    figura2.dibujar()
    figura3.dibujar()

if __name__ == "__main__":
    main()
    
    
# ESTRUCTURALES

# Adapter

class Target:
    def request(self):
        pass

class Adaptee:
    def specific_request(self):
        print("Ejecutando solicitud específica...")

class Adapter(Target):
    def __init__(self, adaptee):
        self.adaptee = adaptee

    def request(self):
        self.adaptee.specific_request()
        
def main():
    adaptee = Adaptee()
    target = Adapter(adaptee)
    target.request()

if __name__ == "__main__":
    main()
    
#Composite

class Component:
    def operation(self):
        pass

class Leaf(Component):
    def operation(self):
        print("Ejecutando operación en hoja...")

class Composite(Component):
    def __init__(self):
        self.children = []

    def add(self, component):
        self.children.append(component)

    def remove(self, component):
        self.children.remove(component)

    def operation(self):
        for child in self.children:
            child.operation()
            
def main():
    composite = Composite()
    composite.add(Leaf())
    composite.add(Leaf())
    composite.operation()

if __name__ == "__main__":
    main()
    
# COMPORTAMIENTO
    
# Observer

class Observer:
    def update(self, mensaje):
        pass

class Sujeto:
    def __init__(self):
        self.observers = []

    def add_observer(self, observer):
        self.observers.append(observer)

    def remove_observer(self, observer):
        self.observers.remove(observer)

    def notificar_observers(self, mensaje):
        for observer in self.observers:
            observer.update(mensaje)
            
class ObserverImpl(Observer):
    def update(self, mensaje):
        print("Recibido mensaje:", mensaje)
        
def main():
    sujeto = Sujeto()
    observer = ObserverImpl()
    sujeto.add_observer(observer)
    sujeto.notificar_observers("Hola, mundo!")

if __name__ == "__main__":
    main()
    
# Strategy
class Strategy:
    def ejecutar(self):
        pass

class EstrategiaA(Strategy):
    def ejecutar(self):
        print("Ejecutando estrategia A...")

class EstrategiaB(Strategy):
    def ejecutar(self):
        print("Ejecutando estrategia B...")

class Contexto:
    def __init__(self, strategy):
        self.strategy = strategy

    def ejecutar(self):
        self.strategy.ejecutar()
        
def main():
    contexto = Contexto(EstrategiaA())
    contexto.ejecutar()

    contexto = Contexto(EstrategiaB())
    contexto.ejecutar()

if __name__ == "__main__":
    main()