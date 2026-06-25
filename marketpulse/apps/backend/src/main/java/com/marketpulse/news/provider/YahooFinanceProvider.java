package com.marketpulse.news.provider;

import org.springframework.stereotype.Component;

@Component
public class YahooFinanceProvider extends AbstractRssNewsProvider {
    @Override
    public String providerKey() {
        return "yahoo-finance";
    }

    @Override
    protected String marketCode() {
        return "US";
    }

    @Override
    protected String sourceName() {
        return "Yahoo Finance";
    }

    @Override
    protected String feedUrl() {
        return "https://finance.yahoo.com/news/rssindex";
    }
}
