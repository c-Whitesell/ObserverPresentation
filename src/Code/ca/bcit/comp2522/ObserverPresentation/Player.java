package ca.bcit.comp2522.ObserverPresentation;

import java.util.List;
import java.util.ArrayList;

public class Player implements Subject{
    private static final int MAX_HEALTH = 100;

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
        if(validateDamage(amount))
        {
            currentHealth -= amount;
            lastChange -= amount;
            notifyOb();
        }
    }

    public void heal(int amount)
    {
        if(validateHeal(amount))
        {
            if(currentHealth + amount < MAX_HEALTH) {
                currentHealth += amount;
                lastChange += amount;
            }
            else
            {
                currentHealth = MAX_HEALTH;
            }
            notifyOb();
        }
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

    private boolean validateDamage(int amount)
    {
       if(amount < 0 )
       {
           throw new IllegalArgumentException("Invalid Damage");
       }
       return true;
    }

    private boolean validateHeal(int amount)
    {
        if(amount < 0)
        {
            throw new IllegalArgumentException("Invalid Healing");
        }
        return true;
    }

}
