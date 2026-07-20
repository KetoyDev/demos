package dev.ketoy.hoichoi.data

/**
 * Holds the currently-selected show/movie id across the host↔KBC boundary. A
 * poster tap calls `openDetails(id)` which stores the id here and navigates to the
 * fixed `details` route; the Details ViewModel reads it back via `selectedShowId()`
 * and fetches the full details by API. Storing the id (instead of threading it
 * through nav-args) keeps the KBC side free of manual argument marshaling and
 * always reflects the most-recently-tapped title.
 */
class SelectionStore {
    @Volatile
    var showId: String = ""
}
