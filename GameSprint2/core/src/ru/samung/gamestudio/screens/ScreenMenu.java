package ru.samung.gamestudio.screens;

import static ru.samung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samung.gamestudio.MyGdxGame;
import ru.samung.gamestudio.components.MovingBackground;
import ru.samung.gamestudio.components.PointCounter;
import ru.samung.gamestudio.components.TextButton;

public class ScreenMenu implements Screen {

    TextButton textButtonStart;
    TextButton textButtonExit;
    MovingBackground background;
    MyGdxGame myGdxGame;


    private int gamePoints;

    public ScreenMenu(MyGdxGame myGdxGame_new) {
        this.myGdxGame = myGdxGame_new;
        background = new MovingBackground("background/restart_bg.png");
        textButtonStart = new TextButton(400, 300, "START");
        textButtonExit = new TextButton(400, 100, "EXIT");

    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {


        if (Gdx.input.justTouched()) {

            Vector3 touch = myGdxGame.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));

            if (textButtonStart.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenGame);
            } else if (textButtonExit.isHit((int) touch.x, (int) touch.y)) {
                System.out.println("Exit");
                Gdx.app.exit();
            }


            /// bird.onClick();
        }

        //  background.move();
        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);

        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);

        textButtonStart.draw(myGdxGame.batch);
        textButtonExit.draw(myGdxGame.batch);
        myGdxGame.batch.end();
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        background.dispose();
        textButtonStart.dispose();
        textButtonExit.dispose();

    }
}
