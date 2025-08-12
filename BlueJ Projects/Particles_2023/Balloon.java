import java.awt.Color;

public class Balloon extends Particle
{
    private int heliumInBalloon;
    private int balloonSize;

    public Balloon()
    {
        super(ParticlesProgram.BALLOON, Color.red);
        heliumInBalloon = 1;
        balloonSize = 0;
    }

    public void addHelium(boolean canAdd) {
        if(canAdd) 
            heliumInBalloon++;
    }

    public int getHeliumInBalloon() {
        return heliumInBalloon;
    }

    public int getBalloonSize() {
        if(heliumInBalloon <1000) 
            return 1;
        else if(heliumInBalloon >= 1000 && heliumInBalloon < 1500)
            return 2;
        else if(heliumInBalloon >= 1500 && heliumInBalloon < 1750)
            return 3;
        else 
            return -1;

    }
}
