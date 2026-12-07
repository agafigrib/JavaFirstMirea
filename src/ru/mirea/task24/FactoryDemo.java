package ru.mirea.task24;

record Complex(int real, int imaginary) {}

interface ComplexAbstractFactory {
    Complex createComplex();
    Complex createComplex(int real, int imaginary);
}

final class ConcreteFactory implements ComplexAbstractFactory {
    public Complex createComplex() { return createComplex(0, 0); }

    public Complex createComplex(int real, int imaginary) {
        return new Complex(real, imaginary);
    }
}

interface Chair {}

record VictorianChair(int age) implements Chair {
    public int getAge() { return age; }
}

final class FunctionalChair implements Chair {
    public int sum(int a, int b) { return a + b; }
}

final class MagicChair implements Chair {
    public void doMagic() { System.out.println("Стул творит магию"); }
}

interface AbstractChairFactory {
    VictorianChair createVictorianChair();
    FunctionalChair createFunctionalChair();
    MagicChair createMagicChair();
}

final class ChairFactory implements AbstractChairFactory {
    public VictorianChair createVictorianChair() { return new VictorianChair(120); }
    public FunctionalChair createFunctionalChair() { return new FunctionalChair(); }
    public MagicChair createMagicChair() { return new MagicChair(); }
}

final class Client {
    private Chair chair;

    public void setChair(Chair chair) { this.chair = chair; }

    public void sit() {
        if (chair == null) throw new IllegalStateException("Сначала выберите стул");
        sit(chair);
    }

    public void sit(Chair chair) {
        System.out.println("Сел на " + chair.getClass().getSimpleName());
    }
}

public class FactoryDemo {
    public static void main(String[] args) {
        System.out.println("Демонстрация фабрик. Ввод с клавиатуры не нужен.");
        ComplexAbstractFactory complexFactory = new ConcreteFactory();
        System.out.println("Комплексное число по умолчанию: " + complexFactory.createComplex());
        System.out.println("Комплексное число 3 − 2i: " + complexFactory.createComplex(3, -2));

        System.out.println("Фабрика создаёт три вида стульев:");
        AbstractChairFactory chairs = new ChairFactory();
        Client client = new Client();
        client.setChair(chairs.createVictorianChair());
        client.sit();
        FunctionalChair functional = chairs.createFunctionalChair();
        client.sit(functional);
        System.out.println("Многофункциональный стул считает 2 + 3 = " + functional.sum(2, 3));
        MagicChair magic = chairs.createMagicChair();
        client.sit(magic);
        magic.doMagic();
    }
}
