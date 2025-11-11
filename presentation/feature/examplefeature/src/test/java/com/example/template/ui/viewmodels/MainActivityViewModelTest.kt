package com.example.template.ui.viewmodels

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityViewModelTest {

//    @Mock
//    private lateinit var rickAndMortyRepository: RickAndMortyRepositoryInterface
//    @Mock
//    private lateinit var cacheRepository: FileExportRepositoryInterface
//
//    private lateinit var viewModel: MainActivityViewModel
//
//    private val episodeGenerator = EpisodeGenerator()
//
//    @Before
//    fun setup() {
//        MockitoAnnotations.openMocks(this)
//        setupMocks()
//
//        viewModel = MainActivityViewModel(rickAndMortyRepository, cacheRepository)
//    }
//
//    @Test
//    fun `Should start with showing episode list`() = runTest {
//        assert(viewModel.uiState.first() is AppScreenState.ShowEpisodes)
//    }
//
//    @Test
//    fun `Open character details page when character is clicked`() = runTest {
//        viewModel.onAction(
//            AppScreenAction.OnRickAndMortyEpisodesAction(
//                EpisodesListAction.OnEpisodeListItemListAction(
//                    EpisodeListItemAction.OnCharacterClicked(CharacterIdentifier(1))
//                )
//            )
//        )
//
//        assert(viewModel.uiState.first() is AppScreenState.ShowCharacterDetails)
//    }
//
//    @Test
//    fun `Pressing back on character details page should open episodes page`() = runTest {
//        viewModel.onAction(
//            AppScreenAction.OnRickAndMortyEpisodesAction(
//                EpisodesListAction.OnEpisodeListItemListAction(
//                    EpisodeListItemAction.OnCharacterClicked(CharacterIdentifier(1))
//                )
//            )
//        )
//
//        viewModel.onAction(AppScreenAction.OnBackPressed)
//
//        assert(viewModel.uiState.first() is AppScreenState.ShowEpisodes)
//    }
//
//    @Test
//    fun `Pressing back on episodes page should close the app`() = runTest {
//        viewModel.onAction(AppScreenAction.OnBackPressed)
//
//        assert(viewModel.uiState.first() is AppScreenState.CloseApp)
//    }
//
//    @Test
//    fun `Pressing navigate back in toolbar on character details page should open episodes page`() =
//        runTest {
//            viewModel.onAction(
//                AppScreenAction.OnRickAndMortyEpisodesAction(
//                    EpisodesListAction.OnEpisodeListItemListAction(
//                        EpisodeListItemAction.OnCharacterClicked(CharacterIdentifier(1))
//                    )
//                )
//            )
//
//            viewModel.onAction(AppScreenAction.OnTopBarAction(TopBarAction.NavigateBack))
//
//            assert(viewModel.uiState.first() is AppScreenState.ShowEpisodes)
//        }
//
//    @Test
//    fun `Pressing navigate back in toolbar on episodes page should NOT close the app`() = runTest {
//        viewModel.onAction(AppScreenAction.OnTopBarAction(TopBarAction.NavigateBack))
//
//        assert(viewModel.uiState.first() is AppScreenState.ShowEpisodes)
//    }
//
//    private fun setupMocks() = runBlocking {
//        Mockito.doReturn(
//            Pager(
//                config = PagingConfig(
//                    pageSize = 20,
//                    enablePlaceholders = false
//                ),
//                pagingSourceFactory = object : PagingSourceFactory<Int, Episode> {
//                    override fun invoke(): PagingSource<Int, Episode> {
//                        return object : PagingSource<Int, Episode>() {
//                            override fun getRefreshKey(state: PagingState<Int, Episode>): Int? {
//                                return state.anchorPosition?.let { anchorPosition ->
//                                    val anchorPage = state.closestPageToPosition(anchorPosition)
//                                    anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
//                                }
//                            }
//
//                            override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Episode> {
//                                return LoadResult.Page(
//                                    data = List(params.loadSize) { episodeGenerator.create() },
//                                    prevKey = null, // Only paging forward.
//                                    nextKey = params.key?.plus(1) ?: 1
//                                )
//                            }
//                        }
//                    }
//                }
//            ).flow
//        ).`when`(rickAndMortyRepository).getEpisodes()
//
//        Mockito.doReturn(
//            Result.Success<Character, NetworkErrorTypes>(
//                CharacterGenerator().create()
//            )
//        )
//            .`when`(rickAndMortyRepository)
//            .getCharacterDetails(CharacterIdentifier(1))
//    }
}