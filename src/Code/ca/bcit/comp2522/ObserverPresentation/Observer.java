package ca.bcit.comp2522.ObserverPresentation;

public interface Observer
{
    void update(int currentHealth, int MAX_Health, int healthChange);
}
