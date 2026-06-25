# REST API

Base path: `/api/v1`

| Method | Path | Description |
| --- | --- | --- |
| `GET` | `/news` | Impact-ranked paginated news feed. Supports `market`, `page`, `size`, and `sort`. |
| `GET` | `/news/{id}` | Single article. |
| `GET` | `/trending` | Top trending tickers. |
| `POST` | `/preferences` | Save user market and display preferences. |
| `POST` | `/watchlist` | Add ticker to watchlist. |
| `DELETE` | `/watchlist/{ticker}` | Remove ticker from watchlist. |
| `POST` | `/events` | Track analytics event. |

