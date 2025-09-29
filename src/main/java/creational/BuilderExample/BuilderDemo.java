package creational.BuilderExample;

public class BuilderDemo {
    public static void main(String[] args) {
        Builder builder = new Builder();
        Director director = new Director();
        director.construct(builder);
        Product product = builder.getResult();
        System.out.println(product);
    }
}