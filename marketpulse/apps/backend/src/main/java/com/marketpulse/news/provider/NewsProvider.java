package com.marketpulse.news.provider;

import java.util.List;

public interface NewsProvider {
    String providerKey();

    List<NormalizedNewsItem> fetch();
}

