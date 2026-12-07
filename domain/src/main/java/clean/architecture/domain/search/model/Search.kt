package clean.architecture.domain.search.model

/**
 * Domain model of a search history entry.
 *
 * @param id The unique identifier of the search.
 * @param text The search query text.
 * @param updatedDate the date when movies were loaded/refreshed.
 * @param lastSeenAt the exact moment when the user last searched/viewed it.
 */
data class Search(
    val id: Int,
    val text: String,
    val updatedDate: Long,
    val lastSeenAt: Long
)
