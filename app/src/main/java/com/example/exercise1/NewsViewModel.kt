import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn

class NewsViewModel(
    private val apiService: NewsApiService,
    private val apiKey: String
) : ViewModel() {

    val newsFlow = Pager(
        config = PagingConfig(
            pageSize = 20,
            enablePlaceholders = false
        ),
        pagingSourceFactory = { NewsPagingSource(apiService, apiKey) }
    ).flow.cachedIn(viewModelScope)
}