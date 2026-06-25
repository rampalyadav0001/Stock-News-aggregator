package com.marketpulse.news.provider;

import org.springframework.stereotype.Component;

@Component
public class EconomicTimesProvider extends AbstractRssNewsProvider {
    @Override
    public String providerKey() {
        return "economic-times";
    }

    @Override
    protected String marketCode() {
        return "INDIA";
    }

    @Override
    protected String sourceName() {
        return "Economic Times Markets";
    }

    @Override
    protected String feedUrl() {
        return "https://economictimes.indiatimes.com/markets/rssfeeds/1977021501.cms";
    }
}
