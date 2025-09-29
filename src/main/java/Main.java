public class Main {
    public static void main(String[] args) {
        System.out.println("Demonstrating Behavioral Design Patterns:");
        behavioral.StrategyExample.Context context = new behavioral.StrategyExample.Context();
        context.setStrategy(new behavioral.StrategyExample.ConcreteStrategyA());
        context.executeStrategy();
        context.setStrategy(new behavioral.StrategyExample.ConcreteStrategyB());
        context.executeStrategy();

        System.out.println("\nDemonstrating Chain of Responsibility:");
        behavioral.ChainOfResponsibilityExample.Client client = new behavioral.ChainOfResponsibilityExample.Client();
        client.handleRequest(10);
        client.handleRequest(30);

        System.out.println("\nDemonstrating Creational Design Patterns:");
        creational.BuilderExample.Director director = new creational.BuilderExample.Director();
        creational.BuilderExample.Builder builder = new creational.BuilderExample.Builder();
        director.construct(builder);
        creational.BuilderExample.Product product = builder.getResult();
        System.out.println("Built Product: " + product);

        creational.PrototypeExample.PrototypeDemo demo = new creational.PrototypeExample.PrototypeDemo();
        creational.PrototypeExample.ConcretePrototype prototype = demo.createClone();
        System.out.println("Cloned Prototype: " + prototype);

        System.out.println("\nDemonstrating Structural Design Patterns:");
        structural.DecoratorExample.DecoratorDemo decoratorDemo = new structural.DecoratorExample.DecoratorDemo();
        decoratorDemo.useDecorators();

        structural.FacadeExample.FacadeDemo facadeDemo = new structural.FacadeExample.FacadeDemo();
        facadeDemo.useFacade();
    }
}