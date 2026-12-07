package clean.architecture.data.db.entity

/**
 * Provides reusable fixtures for entity tests.
 */
object TestUtils {

    /**
     * A sample search history entity.
     */
    val searchEntity = SearchEntity(
        id = 0,
        searchText = "",
        updatedDate = 1L,
        lastSeenAt = 2L
    )
}