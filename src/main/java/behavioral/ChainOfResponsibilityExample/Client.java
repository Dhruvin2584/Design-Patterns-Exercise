package behavioral.ChainOfResponsibilityExample;

public class Client {
    private Handler handlerChain;

    public Client() {
        handlerChain = new ConcreteHandlerA();
        handlerChain.setNextHandler(new ConcreteHandlerB());
    }

    public void handleRequest(int request) {
        handlerChain.handleRequest(request);
    }
}