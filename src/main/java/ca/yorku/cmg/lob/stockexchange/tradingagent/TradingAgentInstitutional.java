package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.Event;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

public class TradingAgentInstitutional extends TradingAgent {
    private final ITradingStrategy strategy;

    public TradingAgentInstitutional(Trader t, StockExchange e, NewsBoard n, ITradingStrategy strategy) {
        super(t, e, n);
        this.strategy = strategy;
    }

    protected void actOnEvent(Event e, int pos, int price) {
        strategy.actOnEvent(e, pos, price);
    }
}
