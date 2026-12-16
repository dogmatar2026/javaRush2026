package level25.task07;

public class Main {
        public static void launchIntoSky(CanFly flyingObject) {
            // Полиморфный вызов: конкретный soar() определяется у переданного объекта
            flyingObject.soar();
        }

        public static void main(String[] args) {
            // Создаём летающие объекты разных типов
            Aircraft aircraft = new Aircraft();
            Eagle eagle = new Eagle();

            // Запускаем их в небо через универсальную взлётную полосу
            launchIntoSky(aircraft);
            launchIntoSky(eagle);

    }
}
