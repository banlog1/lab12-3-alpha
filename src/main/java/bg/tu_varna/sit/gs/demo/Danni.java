package bg.tu_varna.sit.gs.demo;

import org.joml.Vector3f;

// Промени данните тук, запази файла и стартирай Main отново.
public final class Danni {
    private Danni() {}

    // Всеки ред е един връх. Остави z = 0f при 2D задача.
    // RGB са оригиналните цветове на върховете в интервала от 0 до 1.
    public static final float[] VERTICES = {
        // x      y      z    R     G     B
        -0.5f, -0.5f,  0f, 0.5f, 0.3f, 0.2f, // A
         0.4f, -0.1f,  0f, 0.4f, 0.9f, 0.7f, // B
        -0.1f,  0.5f,  0f, 0.3f, 0.3f, 0.0f  // C
    };

    // Фон (R,G,B). За бял фон постави 1f, 1f, 1f.
    public static final Vector3f BACKGROUND = new Vector3f(0f, 0f, 0f);

    // Алфа за целия триъгълник. 0f е невидим, 1f е плътен.
    public static final float ALPHA = 0.5f;

    // Барицентричните тежести за една точка използваш в сметката на хартия.
    // OpenGL интерполира цвета за всяка точка автоматично.
}
