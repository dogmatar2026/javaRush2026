package level25.task08;

public class Main {
    public static void main(String[] args) {
        Renderable renderable = new Renderable() {
            @Override
            public void paint() {
                adjustScale();
                Renderable.validateColorPalette();
            }
        };
        renderable.paint();
        renderable.adjustScale();
        Renderable.validateColorPalette();
    }
}
