package ru.samsung.gamestudio.characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;
import java.util.Random;

public class Tube {
    private static Texture textureUpperTube;
    private static Texture textureDownTube;
    final int width = 175;
    final int height = 600;
    private final int gapHeight = 400;
    int x, gapY;
    private final int distanceBetweenTubes;
    private int padding = 90;
    private int speed = 10;
    Random random = new Random();
    boolean isPointReceived;

    public void setPointReceived() {
        isPointReceived = true;
    }
    public boolean isHit(Bird bird) {
        if (bird.y <= gapY - gapHeight / 2 && bird.x + bird.width >= x && bird.x <= x + width)
            return true;
        if (bird.y + bird.height >= gapY + gapHeight / 2 && bird.x + bird.width >= x && bird.x <= x + width)
            return true;
        return false;
    }
    public boolean needAddPoint(Bird bird) {
        return !isPointReceived && (x+width)<(bird.x+bird.width);

    }
    public Tube(int tubeCount, int tubeIdx) {
        gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        distanceBetweenTubes = (SCR_WIDTH + width) / (tubeCount - 1);
        x = distanceBetweenTubes * tubeIdx + SCR_WIDTH;

        textureUpperTube = new Texture("Tubes/tube_flipped.png");
        textureDownTube = new Texture("Tubes/tube.png");
        isPointReceived = false;
    }
    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - gapHeight / 2 - height, width, height);
    }
    public void move() {
        x -= speed;
        
        if (x < -width) {
            isPointReceived = false;
            x = SCR_WIDTH + distanceBetweenTubes;
            gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        }
    }
    public static void dispose() {
        textureUpperTube.dispose();
        textureDownTube.dispose();
    }
}