chrome.runtime.onInstalled.addListener(() => {
  chrome.alarms.create("marketpulse-refresh", { periodInMinutes: 5 });
});

chrome.alarms.onAlarm.addListener((alarm) => {
  if (alarm.name === "marketpulse-refresh") {
    chrome.storage.local.set({ lastRefreshAt: new Date().toISOString() });
  }
});

