import { render, screen } from "@testing-library/react";
import { QueryClient, QueryClientProvider } from "@tanstack/react-query";
import { NewsFeed } from "./news-feed";

jest.mock("@marketpulse/shared", () => ({
  fetchNews: jest.fn().mockResolvedValue({ content: [], number: 0, size: 20, totalElements: 0, totalPages: 0 }),
  trackEvent: jest.fn()
}));

test("renders loading state", () => {
  render(
    <QueryClientProvider client={new QueryClient()}>
      <NewsFeed />
    </QueryClientProvider>
  );
  expect(screen.getByText(/Loading impact-ranked news/i)).toBeInTheDocument();
});

