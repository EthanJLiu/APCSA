import java.awt.Color;

public class Ship extends GVectorPolygon
{

    public Ship(int windowWidth, int windowHeight)
    {
       super(windowWidth, windowHeight);
       
       addVertex(20,0);
       addVertex(-10, -10);
       addVertex(0,0);
       addVertex(-10,10);
       
       rotate(90);
       recenter();
    }

    // you'll add a method here in version 0.5.1
    
    public Bullet makeBullet(int windowWidth, int windowHeight) {
        Bullet bullet = new Bullet(windowWidth, windowHeight);
        bullet.setLocation(getX(), getY());
        bullet.rotate(getTheta());
        bullet.increaseVelocity(3);
        return bullet;
    }
}