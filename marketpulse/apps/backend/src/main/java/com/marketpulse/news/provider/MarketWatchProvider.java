package com.marketpulse.news.provider;

import org.springframework.stereotype.Component;

@Component
public class MarketWatchProvider extends AbstractRssNewsProvider {
    @Override
    public String providerKey() {
        return "marketwatch";
    }

    @Override
    protected String marketCode() {
        return "US";
    }

    @Override
    protected String sourceName() {
        return "MarketWatch";
    }

    @Override
    protected String feedUrl() {
        return "https://feeds.content.dowjones.io/public/rss/mw_topstories";
    }
}
