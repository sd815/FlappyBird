package ru.samsung.gamestudio;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class MovingBackground {
    private Texture texture;
    public MovingBackground() {
        texture = new Texture("game_bg.png");
    }
    public void draw(Batch batch) {
        batch.draw(texture, 0, 0, SCR_WIDTH, SCR_HEIGHT);
    }
}
