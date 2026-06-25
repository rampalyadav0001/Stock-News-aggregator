package com.marketpulse.news.provider;

import org.springframework.stereotype.Component;

@Component
public class CoinDeskProvider extends AbstractRssNewsProvider {
    @Override
    public String providerKey() {
        return "coindesk";
    }

    @Override
    protected String marketCode() {
        return "CRYPTO";
    }

    @Override
    protected String sourceName() {
        return "CoinDesk";
    }

    @Override
    protected String feedUrl() {
        return "https://www.coindesk.com/arc/outboundfeeds/rss/";
    }
}
