package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.orderbook.Ask;
import ca.yorku.cmg.lob.orderbook.Bid;
import ca.yorku.cmg.lob.stockexchange.events.*;
import ca.yorku.cmg.lob.tradestandards.IOrder;

public class Conservative implements ITradingStrategy {
    private final TradingAgent agent;
    public Conservative(TradingAgent agent) {
        this.agent = agent;
    }

    public void actOnEvent(Event e, int pos, int price) {
        IOrder order = null;
        if (e instanceof GoodNews) {
            order = new Bid(agent.t, e.getSecrity(), (int)Math.round(price * 1.05), (int)Math.round(pos * 0.2), e.getTime());
        }
        else if (e instanceof BadNews) {
            order = new Ask(agent.t, e.getSecrity(), (int)Math.round(price * 0.95), (int)Math.round(pos * 0.2), e.getTime());
        }

        if (order != null)
            agent.exc.submitOrder(order, e.getTime());
    }
}
