package ru.samung.gamestudio.characters;

import static ru.samung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class Brick {  
    private int x;
    private int y;
    int width, height;
    int speed;
    int jumpHeight;
    final int maxHeightOfJump = 200;
    boolean jump = true;
    
    Texture brickTexture;  
    int horizontalSpeed = 5;  

    public Brick(int y, int speed, int brickWidth, int brickHeight) {
        this.x = SCR_WIDTH - brickWidth; 
        this.y = y;
        this.speed = speed;
        this.width = brickWidth;
        this.height = brickHeight;
        
        brickTexture = new Texture("bird/brick0.png"); 
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void onClick() {
        jump = true;
        jumpHeight = maxHeightOfJump + y;
    }

    public void fly() {
        x -= horizontalSpeed;
        
        if (y >= jumpHeight) {
            jump = false;
        }
        if (jump) {
            y += speed;  
        } else {
            y -= speed;  
        }
        if (x + width < 0) {
            x = SCR_WIDTH;  
        }
    }

    public boolean isInField() {
        if (y + height < 0) return false;
        if (y > SCR_HEIGHT) return false;
        return true;
    }

    public void draw(Batch batch) {
        
        batch.draw(brickTexture, x, y, width, height);
    }

    public void dispose() {
        brickTexture.dispose();  
    }
}