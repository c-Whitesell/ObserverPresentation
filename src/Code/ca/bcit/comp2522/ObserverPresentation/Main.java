package ca.bcit.comp2522.ObserverPresentation;

public class Main {

    public static void main(String[] args)
    {
        Player p1;
        screenStatus s1;
        healthBar h1;
        soundPlayer sp1;

        p1 = new Player(100);
        s1 = new screenStatus();
        h1 = new healthBar();
        sp1 = new soundPlayer();

        p1.attach(s1);
        p1.attach(h1);
        p1.attach(sp1);

        p1.takeDamage(25);
        p1.heal(10);

        p1.takeDamage(100);


    }
}
