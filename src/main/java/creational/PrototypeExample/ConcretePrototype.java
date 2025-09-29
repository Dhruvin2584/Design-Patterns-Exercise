package creational.PrototypeExample;

public class ConcretePrototype implements Prototype {
    private String data;

    public ConcretePrototype() {
        this.data = "Initial Data";
    }

    @Override
    public Prototype clone() {
        ConcretePrototype clone = new ConcretePrototype();
        clone.data = this.data;
        return clone;
    }

    @Override
    public String toString() {
        return "ConcretePrototype [data=" + data + "]";
    }
}