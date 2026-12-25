import Canvas.Canvas;

public class Histogram {

    public void draw(String name, double[] values) {
        Canvas canvas = new Canvas(96, 24);
        double max = 0;

        for (double v : values) {
            if (v > max) {
                max = v;
            }
        }

        double scale = max;
        if (scale == 0) {
            scale = 1;
        }

        canvas.printTextLine(1, 0, name);

        for (int i = 0; i < values.length; i++) {
            int h = (int) Math.round(values[i] / scale * 18);
            int x = 5 + i * 3;

            for (int j = 0; j < h; j++) {
                canvas.setPixel(x, 20 - j, "#");
                canvas.setPixel(x + 1, 20 - j, "#");
            }

            canvas.printTextLine(x, 22, String.format("%02d", i + 1));
        }

        for (int i = 4; i < 95; i++) {
            canvas.setPixel(i, 21, "-");
        }

        for (int i = 2; i <= 21; i++) {
            canvas.setPixel(3, i, "|");
        }

        System.out.println(canvas);
        System.out.printf("Максимум: %.2f%n", max);
    }
}