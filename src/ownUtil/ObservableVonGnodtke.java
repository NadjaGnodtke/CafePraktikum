package ownUtil;

public interface ObservableVonGnodtke {

	public void addObserver(ObserverVonGnodtke obs);

	public void removeObserver(ObserverVonGnodtke obs);

	public void notifyObserver();
}
