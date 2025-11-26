# Implementación del Patrón Observer

Este repositorio contiene implementaciones del **Patrón de Diseño Observer** en C++ y Java.

## Descripción General

El patrón Observer es un patrón de diseño de comportamiento que define una dependencia de uno a muchos entre objetos. Cuando un objeto (el Sujeto) cambia de estado, todos sus dependientes (Observadores) son notificados y actualizados automáticamente.

## Implementación en C++

### Componentes

- **Observer (Interfaz)**: Clase base abstracta con un método virtual puro `update(int v)`
- **Subject**: Administra una colección de observadores y los notifica cuando es necesario

### Características Principales

```cpp
class Observer {
    virtual void update(int v) = 0;
};

class Subject {
    void attach(Observer* o);
    void notify(int v);
};
```

### Ejemplo de Uso

```cpp
class ConcreteObserver : public Observer {
    void update(int v) override {
        // Manejar actualización
    }
};

Subject subject;
ConcreteObserver observer1;
subject.attach(&observer1);
subject.notify(42);
```

## Implementación en Java

### Componentes

- **Observer (Interfaz)**: Interfaz con método `update(String msg)`
- **Sujeto**: Administra una lista de observadores y los notifica

### Características Principales

```java
interface Observer {
    void update(String msg);
}

class Sujeto {
    void agregar(Observer o);
    void notificar(String m);
}
```

### Ejemplo de Uso

```java
class ConcreteObserver implements Observer {
    public void update(String msg) {
        // Manejar actualización
    }
}

Sujeto sujeto = new Sujeto();
ConcreteObserver observer1 = new ConcreteObserver();
sujeto.agregar(observer1);
sujeto.notificar("Hola");
```

## Diferencias Entre las Implementaciones

| Característica | C++ | Java |
|----------------|-----|------|
| **Parámetro de Update** | `int v` | `String msg` |
| **Nombre del Sujeto** | `Subject` | `Sujeto` |
| **Método para Agregar** | `attach()` | `agregar()` |
| **Método para Notificar** | `notify()` | `notificar()` |
| **Almacenamiento de Observers** | `std::vector<Observer*>` | `ArrayList<Observer>` |

## Casos de Uso

El patrón Observer se utiliza comúnmente en:
- Sistemas de manejo de eventos
- Arquitecturas Modelo-Vista-Controlador (MVC)
- Monitoreo de datos en tiempo real
- Sistemas de publicación-suscripción
- Frameworks de interfaces gráficas
