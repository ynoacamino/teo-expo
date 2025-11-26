import java.util.ArrayList;
import java.util.List;

interface Observer {
  void update(String msg);
}

class Sujeto {

  private final List<Observer> obs = new ArrayList<>();

  void agregar(Observer o) {
    obs.add(o);
  }

  void notificar(String m) {
    for (Observer o : obs) {
      o.update(m);
    }
  }
}
