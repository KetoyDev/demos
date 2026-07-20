package dev.ketoy.hoichoi.ketoyscreens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.ketoy.annotations.KetoyViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * The single, app-scoped catalog ViewModel shared by the Home, Upcoming and Search
 * tabs (ADR-0011 "duo": one shared browse VM + a per-screen [DetailsViewModel]).
 *
 * Because `MainActivity` wraps the `NavHost` in a `KetoyRuntimeHost`, every tab that
 * calls `ketoyViewModel<CatalogViewModel>()` resolves the **same instance** with one
 * lifecycle — so the featured/rail data fetched for Home is reused when the user
 * opens Upcoming or Search (no refetch, one source of truth). Each slice is its own
 * `StateFlow`; screens collect only the slice they render.
 */
@KetoyViewModel
class CatalogViewModel : ViewModel() {
    private val _home = MutableStateFlow(HomeUiState())
    val home: StateFlow<HomeUiState> = _home.asStateFlow()

    private val _upcoming = MutableStateFlow(UpcomingUiState())
    val upcoming: StateFlow<UpcomingUiState> = _upcoming.asStateFlow()

    private val _search = MutableStateFlow(SearchUiState())
    val search: StateFlow<SearchUiState> = _search.asStateFlow()

    init {
        loadHome()
        loadUpcoming()
        loadPopular()
    }

    private fun loadHome() =
        viewModelScope.launch {
            _home.value =
                HomeUiState(
                    featured = homeFeaturedList(),
                    railTitles = homeRailTitles(),
                    railImages = homeRailImages(),
                    railItemTitles = homeRailItemTitles(),
                    railItemIds = homeRailItemIds(),
                    loading = false,
                )
        }

    private fun loadUpcoming() =
        viewModelScope.launch {
            _upcoming.value = UpcomingUiState(upcomingList(), loading = false)
        }

    private fun loadPopular() =
        viewModelScope.launch {
            _search.value = _search.value.copy(popular = searchPopular(), loading = false)
        }

    fun search(query: String) =
        viewModelScope.launch {
            _search.value = _search.value.copy(results = searchQuery(query))
        }
}
