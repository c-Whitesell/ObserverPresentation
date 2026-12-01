package ca.bcit.comp2522.ObserverPresentation;

import java.util.List;
import java.util.ArrayList;

public class Player implements Subject{
    private static final int MAX_HEALTH = 100;

    private final List<Observer> observers;


    private int currentHealth;
    private int healthChange;
    private int lastChange;



    public Player(final int currentHealth)
    {
        observers = new ArrayList<>();
        this.currentHealth = currentHealth;
    }


    public void takeDamage(int amount)
    {

    }

    public void heal(int amount)
    {

    }


    @Override
    public void notifyOb()
    {
        for(Observer o : observers)
        {
            o.update(currentHealth, MAX_HEALTH, lastChange);
        }
    }

    @Override
    public void attach(Observer o)
    {

    }

    @Override
    public void detach(Observer o)
    {

    }
}
