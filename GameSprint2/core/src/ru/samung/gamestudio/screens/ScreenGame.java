package ru.samung.gamestudio.screens;

import static ru.samung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samung.gamestudio.characters.Brick;  
import ru.samung.gamestudio.components.MovingBackground;
import ru.samung.gamestudio.MyGdxGame;
import ru.samung.gamestudio.components.PointCounter;
import ru.samung.gamestudio.characters.Glass;  

public class ScreenGame implements Screen {
    MyGdxGame myGdxGame;
    Brick brick;  
    int glassCount = 3;  
    Glass[] glasses;  
    boolean isGameOver;
    final int pointCounterMarginTop = 60;
    final int pointCounterMarginRight = 400;
    
    PointCounter pointCounter;
    MovingBackground background;
    
    public ScreenGame(MyGdxGame myGdxGame_new) {
        this.myGdxGame = myGdxGame_new;
        brick = new Brick(0, 10, 130, 70);  
        initGlasses();  
        String path = "background/game_bg.png";
        background = new MovingBackground(path);
        pointCounter = new PointCounter(SCR_WIDTH - pointCounterMarginRight, SCR_HEIGHT - pointCounterMarginTop);
    }
    
    public void initGlasses() {  
        glasses = new Glass[glassCount];
        for (int i = 0; i < glasses.length; i++) {
            glasses[i] = new Glass(glassCount, i);
        }
    }
    
    @Override
    public void show() {
        brick.setY(SCR_HEIGHT / 2);
        isGameOver = false;
        gamePoints = -3;
        initGlasses();
    }
    
    int gamePoints;
    
    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched()) {
            brick.onClick();
        }
        background.move();
        brick.fly();
        
        if (!brick.isInField()) {
            System.out.println("not in field");
            isGameOver = true;
        }
        
        if (isGameOver) {
            myGdxGame.screenRestart.setGamePoints(gamePoints);
            myGdxGame.setScreen(myGdxGame.screenRestart);
        }
        
        for (Glass glass : glasses) {  
            glass.move();
            if (glass.isHit(brick)) {
                isGameOver = true;
                System.out.println("hit");
            } else if (glass.needAddPoint(brick)) {
                gamePoints += 1;
                glass.setPointReceived();
                System.out.println(gamePoints);
            }
        }
        
        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);
        
        brick.draw(myGdxGame.batch);
        for (Glass glass : glasses) {  
            glass.draw(myGdxGame.batch);
        }
        
        pointCounter.draw(myGdxGame.batch, gamePoints);
        myGdxGame.batch.end();
    }
    
    @Override
    public void resize(int width, int height) {}
    
    @Override
    public void pause() {}
    
    @Override
    public void resume() {}
    
    @Override
    public void hide() {}
    
    @Override
    public void dispose() {
        for (Glass glass : glasses) glass.dispose();
        background.dispose();
        brick.dispose();
        pointCounter.dispose();
    }
}