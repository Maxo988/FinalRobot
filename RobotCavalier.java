import java.util.Random;
/**
 * Décrivez votre classe RobotCavalier ici.
 *
 * @author (votre nom)
 * @version (un numéro de version ou une date)
 */
public class RobotCavalier extends Robot
//C'est le mien !
{

    /**
     * Constructeur d'objets de classe RobotCavalier
     */
    public RobotCavalier(int x, int y)
    {
        super(x, y);
        canvasRobot = new CanvasRobot(color);
        canvasRobot.drawRobot(x, y);
    }


    public void move()
    {
        int ox, oy;
        ox = x;
        oy = y;
        
        Random rand = new Random();
        int dir = rand.nextInt(8);
        
        switch (dir) {
            case 0:
                ox ++;
                oy -= 2;
                break;
            case 1:
                ox += 2;
                oy --;
                break;
            case 2:
                ox += 2;
                oy ++;
                break;
            case 3:
                ox ++;
                oy += 2;
                break;
            case 4:
                ox --;
                oy += 2;
                break;
            case 5:
                ox -= 2;
                oy ++;
                break;
            case 6:
                ox -= 2;
                oy --;
                break;
            case 7:
                ox --;
                oy -= 2;
                break;
        }
        if (world.noCollisionOk(ox, oy)) {
            x = ox;
            y = oy;
        }
        canvasRobot.drawRobot(x, y);
    }
}
