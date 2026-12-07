package clean.architecture.domain.search.model

/**
 * Provides reusable fixtures for domain model tests.
 */
object TestUtils {

    /**
     * A sample search.
     */
    val search = Search(
        id = 0,
        text = "",
        updatedDate = 1L,
        lastSeenAt = 2L
    )
}