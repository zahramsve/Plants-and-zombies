import javax.swing.*;
import java.awt.*;

public class NormalZombie extends Zombies {

    Handler handler;
    static boolean nonLoose=true;
    public NormalZombie(int x, int y, ID id ,Handler handler) {
        super(x, y, id);
        this.handler = handler;
        Health=100;
        velX = -0.000000000001d;
        velY = 0d;
    }

    public void tick() {
        x += velX;
        y += velY;
        x= Game.clamp(x,240);
        collision();
    }

    private void collision(){
        boolean blocked = false;
        for(int i=0 ; i<handler.object.size() ;i++){
            Entity tempObject = handler.object.get(i);
            if(tempObject.getId() == ID.pea )
            {
                if(getBounds().intersects(tempObject.getBounds())){
                   Health -=20;
                    System.out.println(Health);
                }
            }
            else if(tempObject.getId() == ID.SunFlower ||tempObject.getId() == ID.PeaShooter||tempObject.getId() == ID.ReaPeater)
            {
                if(getBounds().intersects(tempObject.getBounds())){
                    blocked = true;
                }
            }
            else if(tempObject.getId() == ID.Potato){
                if(getBounds().intersects(tempObject.getBounds())){
                    Health=0;
                }
            }

        }
        velX = blocked ? 0d : -0.000000000001d;
    }

    public void render(Graphics g) {
        ImageIcon zombies = new ImageIcon("NormalZombie.gif");

//        Graphics2D g2d = (Graphics2D) g;
//        g.setColor(Color.green);
//        g2d.draw(getBounds());
        g.drawImage(zombies.getImage() , x, y,null);

        if(Health<=0){
            handler.removeObject(this);
        }

        g.setColor(Color.gray);
        g.fillRect(x+15,y+95,50,5);

        g.setColor(Color.green);
        g.fillRect(x+15,y+95,Health/2,5);

        g.setColor(Color.white);
        g.drawRect(x+15,y+95,50,5);

        if(x==240){
            System.out.println("true");
            handler.looseGame(g);
            MouseInput.overClick=true;
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x,y+15,65,75);
    }

}
