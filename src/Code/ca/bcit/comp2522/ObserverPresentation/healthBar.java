package ca.bcit.comp2522.ObserverPresentation;

public class healthBar implements Observer{

    @Override
    public void update(int currentHealth, int maxHealth, int change)
    {
        System.out.println("[HealthBar]" + "Health " + currentHealth + "/" + maxHealth);
    }
}
