package ca.bcit.comp2522.ObserverPresentation;

import java.util.List;
import java.util.ArrayList;

public class Player implements Subject{
    private static final int MAX_HEALTH = 100;
    private static final int MIN_HEALTH = 0;

    private final List<Observer> observers;


    private int currentHealth;
    private int lastChange;



    public Player(final int currentHealth)
    {
        observers = new ArrayList<>();
        this.currentHealth = currentHealth;
    }


    public void takeDamage(int amount)
    {
        validateDamage(amount);

        if(currentHealth > amount)
        {
            currentHealth -= amount;
            lastChange = -1 * amount;
        }
        else
        {
            lastChange = -1 * currentHealth;
            currentHealth = MIN_HEALTH;
        }
        notifyOb();

    }

    public void heal(int amount)
    {
        validateHeal(amount);
        if(currentHealth + amount < MAX_HEALTH)
        {
            currentHealth += amount;
            lastChange = amount;
        }
        else
        {
            lastChange = (MAX_HEALTH - currentHealth);
            currentHealth = MAX_HEALTH;
        }
        notifyOb();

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
        if(observers.contains(o) ||
           o == null)
        {
            throw new IllegalArgumentException("Invalid Observer");
        }

        observers.add(o);
    }

    @Override
    public void detach(Observer o)
    {
        observers.remove(o);
    }

    private void validateDamage(int amount)
    {
       if(amount < 0 )
       {
           throw new IllegalArgumentException("Invalid Damage");
       }

    }

    private void validateHeal(int amount)
    {
        if(amount < 0)
        {
            throw new IllegalArgumentException("Invalid Healing");
        }

    }

}
