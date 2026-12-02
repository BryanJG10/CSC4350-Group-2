package com.DiningHallreview.app.web.dto;

import java.util.Set;

/**
 * ReviewRequest.java
 *
 * What the review form posts. Only the three fields a student controls are
 * here. The id and the time are set by the server, and the author comes from
 * the account the review is linked to, never from the browser.
 *
 * Tags arrive as labels, the same words the browser shows, and the service
 * turns them into rows from the ReviewTag table.
 *
 * Rating and text limits are checked by the review endpoint when it lands.
 */
public record ReviewRequest(int rating, String text, Set<String> tags) {
}
