#include <vector>

class Observer {
public:
    virtual void update(int v) = 0;
    virtual ~Observer() = default;
};

class Subject {
    std::vector<Observer*> obs;

public:
    void attach(Observer* o) { obs.push_back(o); }

    void notify(int v) {
        for (auto o : obs) {
            o->update(v);
        }
    }
};
