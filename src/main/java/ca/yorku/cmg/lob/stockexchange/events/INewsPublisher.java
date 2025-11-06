package ca.yorku.cmg.lob.stockexchange.events;

import ca.yorku.cmg.lob.stockexchange.tradingagent.INewsObserver;

public interface INewsPublisher {
    void register(String ticker, INewsObserver observer);
    void notifyObservers(Event e);
}