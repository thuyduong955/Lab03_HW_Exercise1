import androidx.paging.PagingSource
import androidx.paging.PagingState

class NewsPagingSource(
    private val newsApiService: NewsApiService,
    private val apiKey: String
) : PagingSource<Int, Article>() {

    override fun getRefreshKey(state: PagingState<Int, Article>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Article> {
        return try {
            val currentPage = params.key ?: 1

            val response = newsApiService.getArticles(
                query = "android", // Bạn có thể thay đổi từ khóa tìm kiếm tại đây
                pageSize = params.loadSize,
                page = currentPage,
                apiKey = apiKey
            )

            val articles = response.articles

            LoadResult.Page(
                data = articles,
                prevKey = if (currentPage == 1) null else currentPage - 1,
                nextKey = if (articles.isEmpty()) null else currentPage + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}