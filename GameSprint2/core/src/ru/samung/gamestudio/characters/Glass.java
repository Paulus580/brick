package ru.samung.gamestudio.characters;

import static ru.samung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.Random;

public class Glass {  
    Texture textureUpperGlass;
    Texture textureDownGlass;
    
    Random random;
    
    int x, gapY;
    int distanceBetweenGlasses;
    boolean isPointReceived;
    
    int speed = 10;
    final int width = 200;
    final int height = 700;
    int gapHeight = 500;
    int padding = 100;
    
    public Glass(int glassCount, int glassIdx) {
        random = new Random();
        
        gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        distanceBetweenGlasses = (SCR_WIDTH + width) / (glassCount - 1);
        x = -width + distanceBetweenGlasses * glassIdx;  
        
        textureUpperGlass = new Texture("tube/glass_top.png");   
        textureDownGlass = new Texture("tube/glass_bottom.png");
        
        isPointReceived = false;
    }
    
    public void draw(Batch batch) {
        batch.draw(textureUpperGlass, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownGlass, x, gapY - gapHeight / 2 - height, width, height);
    }
    
    public void move() {
        
        x += speed;  
        
        if (x > SCR_WIDTH) {  
            isPointReceived = false;
            x = -width - distanceBetweenGlasses;  
            gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        }
    }
    
    public boolean isHit(Brick brick) {
 
        if (brick.getY() <= gapY - gapHeight / 2 && 
            brick.getX() + brick.width >= x && 
            brick.getX() <= x + width)
            return true;
        if (brick.getY() + brick.height >= gapY + gapHeight / 2 && 
            brick.getX() + brick.width >= x && 
            brick.getX() <= x + width)
            return true;
        
        return false;
    }
    
    public boolean needAddPoint(Brick brick) {
        return !isPointReceived && brick.getX() < x;
    }
    
    public void setPointReceived() {
        isPointReceived = true;
    }
    
    public void dispose() {
        textureDownGlass.dispose();
        textureUpperGlass.dispose();
    }
}