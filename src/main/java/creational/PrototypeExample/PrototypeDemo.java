package creational.PrototypeExample;

public class PrototypeDemo {
    public ConcretePrototype createClone() {
        ConcretePrototype prototype = new ConcretePrototype();
        return (ConcretePrototype) prototype.clone();
    }
}