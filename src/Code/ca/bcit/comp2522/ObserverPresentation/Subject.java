package ca.bcit.comp2522.ObserverPresentation;

interface Subject
{
    void attach(Observer o);
    void detach(Observer o);
    void notifyOb();
}
