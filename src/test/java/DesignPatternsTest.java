package com.example;

import behavioral.StrategyExample.*;
import behavioral.ChainOfResponsibilityExample.*;
import creational.BuilderExample.*;
import creational.PrototypeExample.*;
import structural.DecoratorExample.*;
import structural.FacadeExample.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DesignPatternsTest {

    @BeforeEach
    void setUp() {
        // Initialize any required objects before each test
    }

    // Test for Strategy Pattern
    @Test
    void testStrategyPattern() {
        Context context = new Context();
        context.setStrategy(new ConcreteStrategyA());
        assertDoesNotThrow(() -> context.executeStrategy());
        context.setStrategy(new ConcreteStrategyB());
        assertDoesNotThrow(() -> context.executeStrategy());
    }

    // Test for Chain of Responsibility Pattern
    @Test
    void testChainOfResponsibility() {
        Client client = new Client();
        client.handleRequest(10); // Should be handled by ConcreteHandlerA
        client.handleRequest(30); // Should be handled by ConcreteHandlerB
        // No assertion for output, as it prints to console; test for no exceptions
        assertDoesNotThrow(() -> {
            client.handleRequest(15);
            client.handleRequest(25);
        });
    }

    // Test for Builder Pattern
    @Test
    void testBuilderPattern() {
        Builder builder = new Builder();
        Director director = new Director();
        director.construct(builder);
        Product product = builder.getResult();
        assertNotNull(product);
        assertEquals("Part A", product.toString().split("partA=")[1].split(",")[0]);
        assertEquals("Part B", product.toString().split("partB=")[1].split(",")[0]);
        assertEquals("Part C", product.toString().split("partC=")[1].split("]")[0]);
    }

    // Test for Prototype Pattern
    @Test
    void testPrototypePattern() {
        PrototypeDemo demo = new PrototypeDemo();
        ConcretePrototype original = new ConcretePrototype();
        ConcretePrototype clone = (ConcretePrototype) demo.createClone();
        assertNotSame(original, clone); // Ensure different instances
        assertEquals(original.toString(), clone.toString()); // Ensure same data
    }

    // Test for Decorator Pattern
    @Test
    void testDecoratorPattern() {
        Component component = new ConcreteComponent();
        Component decoratorA = new ConcreteDecoratorA(component);
        Component decoratorB = new ConcreteDecoratorB(decoratorA);
        assertDoesNotThrow(decoratorB::operation);
        // No direct way to assert console output; test for no exceptions
    }

    // Test for Facade Pattern
    @Test
    void testFacadePattern() {
        FacadeDemo facadeDemo = new FacadeDemo();
        assertDoesNotThrow(facadeDemo::useFacade);
        // No direct way to assert console output; test for no exceptions
    }
}