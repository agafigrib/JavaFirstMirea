package ru.mirea.task28;

public class Car {
    // Статический вложенный класс можно создать без объекта Car.
    public static class Engine {
        private boolean running;

        public void start() { running = true; }
        public void stop() { running = false; }
        public boolean isRunning() { return running; }
    }

    // Внутренний класс видит поля конкретного автомобиля.
    public class Dashboard {
        public void show() {
            String state = engine.isRunning() ? "двигатель запущен" : "двигатель остановлен";
            System.out.println(model + " — " + state);
        }
    }

    private final String model;
    private final Engine engine = new Engine();
    private final Dashboard dashboard = new Dashboard();

    public Car(String model) {
        this.model = model;
    }

    public void start() {
        engine.start();
        dashboard.show();
    }

    public void stop() {
        engine.stop();
        dashboard.show();
    }

    public static void main(String[] args) {
        System.out.println("Демонстрация вложенных классов автомобиля. Ввод с клавиатуры не нужен.");
        Car car = new Car("Лада");

        // У класса нет имени. Он реализует Runnable прямо здесь.
        Runnable trip = new Runnable() {
            @Override
            public void run() {
                car.start();
                System.out.println("Поездка");
                car.stop();
            }
        };
        trip.run();
    }
}
