package level25.task08;

public interface Renderable {
    public void paint();
    public default void adjustScale(){
        System.out.println("Размер объекта скорректирован по умолчанию.");
    }
    public static void validateColorPalette(){
        System.out.println("Цветовая палитра проверена, всё в порядке!");
    }

}
