package com.marketpulse.news.provider;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public abstract class AbstractRssNewsProvider implements NewsProvider {
    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(8))
            .build();

    protected abstract String marketCode();

    protected abstract String sourceName();

    protected abstract String feedUrl();

    @Override
    public List<NormalizedNewsItem> fetch() {
        try {
            HttpRequest request = HttpRequest.newBuilder(URI.create(feedUrl()))
                    .timeout(Duration.ofSeconds(15))
                    .header("User-Agent", "MarketPulse/0.1 (+https://marketpulse.local)")
                    .GET()
                    .build();
            String xml = httpClient.send(request, HttpResponse.BodyHandlers.ofString()).body();
            return parse(xml);
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to fetch RSS feed " + providerKey(), exception);
        }
    }

    private List<NormalizedNewsItem> parse(String xml) throws Exception {
        var factory = DocumentBuilderFactory.newInstance();
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        factory.setNamespaceAware(false);
        var builder = factory.newDocumentBuilder();
        var document = builder.parse(new InputSource(new StringReader(xml)));
        NodeList items = document.getElementsByTagName("item");
        List<NormalizedNewsItem> results = new ArrayList<>();
        for (int i = 0; i < Math.min(items.getLength(), 20); i++) {
            Element item = (Element) items.item(i);
            String title = text(item, "title");
            String url = text(item, "link");
            if (title.isBlank() || url.isBlank()) {
                continue;
            }
            results.add(new NormalizedNewsItem(
                    marketCode(),
                    sourceName(),
                    title,
                    stripHtml(text(item, "description")),
                    url,
                    imageUrl(item),
                    publishedAt(text(item, "pubDate"))
            ));
        }
        return results;
    }

    private String text(Element element, String tagName) {
        NodeList nodes = element.getElementsByTagName(tagName);
        if (nodes.getLength() == 0 || nodes.item(0).getTextContent() == null) {
            return "";
        }
        return nodes.item(0).getTextContent().trim();
    }

    private String imageUrl(Element item) {
        NodeList media = item.getElementsByTagName("media:content");
        if (media.getLength() > 0 && media.item(0) instanceof Element element) {
            return element.getAttribute("url");
        }
        return null;
    }

    private Instant publishedAt(String value) {
        if (value == null || value.isBlank()) {
            return Instant.now();
        }
        try {
            return ZonedDateTime.parse(value, DateTimeFormatter.RFC_1123_DATE_TIME.withLocale(Locale.ENGLISH)).toInstant();
        } catch (RuntimeException exception) {
            return Instant.now();
        }
    }

    private String stripHtml(String value) {
        return value == null ? null : value.replaceAll("<[^>]+>", " ").replaceAll("\\s+", " ").trim();
    }
}

