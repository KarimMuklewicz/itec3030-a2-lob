package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

public class TradingAgentFactory extends AbstractTradingAgentFactory {
    public TradingAgent createAgent(String type, String style, Trader t, StockExchange e, NewsBoard n) {
        TradingAgent base = null;
        ITradingStrategy strategy = null;

        // Choose agent type
        if ("Institutional".equalsIgnoreCase(type)) {
            base = new TradingAgentInstitutional(t, e, n, null);
        }
        else if ("Retail".equalsIgnoreCase(type)) {
            base = new TradingAgentRetail(t, e, n, null);
        }

        // Choose strategy type
        if ("Aggressive".equalsIgnoreCase(style)) {
            strategy = new Aggressive(base);
        }
        else if ("Conservative".equalsIgnoreCase(style)) {
            strategy = new Conservative(base);
        }

        // Create agent
        if (base instanceof TradingAgentInstitutional) {
            return new TradingAgentInstitutional(t, e, n, strategy);
        }
        else {
            return new TradingAgentRetail(t, e, n, strategy);
        }
    }
}
