package ca.bcit.comp2522.ObserverPresentation;

public class screenStatus implements Observer{


    @Override
    public void update(int currentHealth, int maxHealth, int change)
    {
        if(change > 0)
        {
            System.out.println("You healed " + change + " amount");
        }
        else if(change < 0)
        {
            System.out.println("You took " + change + " damage");
        }

        if(currentHealth == 0)
        {
            System.out.println("You died!!");
        }
    }
}
