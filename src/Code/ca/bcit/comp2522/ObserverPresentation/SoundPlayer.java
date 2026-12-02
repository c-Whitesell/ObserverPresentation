package ca.bcit.comp2522.ObserverPresentation;

public class SoundPlayer implements Observer {


    @Override
    public void update(int currentHealth, int maxHealth, int change)
    {
        if(change > 0)
        {
            System.out.println("*Ding* (healing)");
        }
        else if (change < 0)
        {
            System.out.println("*OUCH* (damaged)");
        }

        if(currentHealth == 0)
        {
            System.out.println("*Womp Womp* (game over)");
        }
    }
}
