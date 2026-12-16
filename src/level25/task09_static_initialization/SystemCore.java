package level25.task09_static_initialization;

public class SystemCore {
    //нестатический блок инициализации.
    {
        System.out.println("Система: глобальная инициализация завершена.");
    }
    //статический блок инициализации
    static {
        System.out.println("Компонент: индивидуальная настройка завершена.");
    }
}
