package com.novabank.onboarding;
class AppLogger {
    private final String service, requestId; private final StringBuilder entries = new StringBuilder();
    AppLogger(String service, String requestId) { this.service = service; this.requestId = requestId; }
    void info(String message) { entries.append("2026-07-17T09:00:01Z INFO ").append(service).append(' ').append(requestId).append(' ').append(message).append('\n'); }
    String entries() { return entries.toString(); }
}
