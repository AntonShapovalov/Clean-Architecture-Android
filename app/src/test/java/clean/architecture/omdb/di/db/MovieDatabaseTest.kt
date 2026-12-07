package clean.architecture.omdb.di.db

import android.content.Context
import androidx.room.Room
import clean.architecture.data.db.MovieDatabase
import clean.architecture.data.db.entity.TestUtils
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import kotlin.test.assertEquals

@RunWith(RobolectricTestRunner::class)
class MovieDatabaseTest {

    @Test
    fun `when reading fresh database, then order searches by last seen`() = runTest {
        // Given
        val context = RuntimeEnvironment.getApplication() as Context
        val database = Room.inMemoryDatabaseBuilder(context, MovieDatabase::class.java).build()
        val entity1 = TestUtils.searchEntity.copy(
            id = 1,
            searchText = "first",
            updatedDate = 101L,
            lastSeenAt = 900L
        )
        val entity2 = TestUtils.searchEntity.copy(
            id = 2,
            searchText = "second",
            updatedDate = 202L,
            lastSeenAt = 1200L
        )

        try {
            database.searchDao().insert(entity1)
            database.searchDao().insert(entity2)

            // When
            val searches = database.searchDao().getAll().first()

            // Then
            assertEquals(listOf(2, 1), searches.map { it.id })
            assertEquals(listOf(202L, 101L), searches.map { it.updatedDate })
            assertEquals(listOf(1200L, 900L), searches.map { it.lastSeenAt })
        } finally {
            database.close()
        }
    }
}
