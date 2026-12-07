package clean.architecture.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Represents a search history entity in the database.
 *
 * @param id The unique identifier for the search history item.
 * @param searchText The search query text.
 * @param updatedDate The date when movies were loaded/refreshed.
 * @param lastSeenAt The exact moment when the user last searched/viewed it.
 */
@Entity(tableName = "search_history")
data class SearchEntity(
    @PrimaryKey(autoGenerate = true) val id: Int,
    @ColumnInfo(name = "search_text") val searchText: String,
    @ColumnInfo(name = "updated_date") val updatedDate: Long,
    @ColumnInfo(name = "last_seen_at") val lastSeenAt: Long
)
