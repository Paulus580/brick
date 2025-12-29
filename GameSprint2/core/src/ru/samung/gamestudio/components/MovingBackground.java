package ru.samung.gamestudio.components;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import ru.samung.gamestudio.MyGdxGame;

public class MovingBackground {
    Texture texture;
    
    int texture2X, texture1X;
    int speed = 2;
    boolean moveRight = true;  
    
    public MovingBackground(String path) {
        texture1X = 0;
        texture2X = MyGdxGame.SCR_WIDTH;
        texture = new Texture(path);
    }
    
    public void move() {
        if (moveRight) {

            texture1X += speed;
            texture2X += speed;
        } else {
  
            texture1X -= speed;
            texture2X -= speed;
        }
        
        if (texture1X >= MyGdxGame.SCR_WIDTH) {  
            texture1X = -MyGdxGame.SCR_WIDTH;
        }
        if (texture2X >= MyGdxGame.SCR_WIDTH) {
            texture2X = -MyGdxGame.SCR_WIDTH;
        }
    }
    
    public void draw(Batch batch) {
        batch.draw(texture, texture1X, 0, MyGdxGame.SCR_WIDTH + 2, MyGdxGame.SCR_HEIGHT);
        batch.draw(texture, texture2X, 0, MyGdxGame.SCR_WIDTH + 2, MyGdxGame.SCR_HEIGHT);
    }
    
    public void dispose() {
        texture.dispose();
    }
}