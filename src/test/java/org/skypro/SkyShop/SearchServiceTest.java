package org.skypro.SkyShop;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.SkyShop.model.search.SearchResult;
import org.skypro.SkyShop.model.search.Searchable;
import org.skypro.SkyShop.service.SearchService;
import org.skypro.SkyShop.service.StorageService;

import java.util.List;

import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
public class SearchServiceTest {

    @Mock
    StorageService storageService;

    @InjectMocks
    SearchService searchService;

    @Test
    public void testSearch_whenEmptyRequest_thenReturnsEmptyList() {
        Mockito.when(storageService.getAllSearchables()).thenReturn(List.of());
        List<SearchResult> result = searchService.search("");
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void testSearch_whenRequestNoMatch_thenReturnsEmptyList() {
        Searchable searchable1 = mock(Searchable.class);
        Mockito.when(searchable1.getSearchTerm()).thenReturn("product1");
        Searchable searchable2 = mock(Searchable.class);
        Mockito.when(searchable2.getSearchTerm()).thenReturn("product2");
        Mockito.when(storageService.getAllSearchables()).thenReturn(List.of(searchable1, searchable2));

        List<SearchResult> result = searchService.search("test");

        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void testSearch_whenRequestMatch_thenReturnsMatchingResult() {
        Searchable searchable1 = mock(Searchable.class);
        Mockito.when(searchable1.getSearchTerm()).thenReturn("product1");
        Searchable searchable2 = mock(Searchable.class);
        Mockito.when(searchable2.getSearchTerm()).thenReturn("product2");
        Searchable searchable3 = mock(Searchable.class);
        Mockito.when(searchable3.getSearchTerm()).thenReturn("product3");
        Mockito.when(storageService.getAllSearchables()).thenReturn(List.of(searchable1, searchable2, searchable3));

        List<SearchResult> result = searchService.search("product");

        Assertions.assertEquals(3, result.size());
        Assertions.assertTrue(result.stream()
                .allMatch(e -> e.getTitle().contains("product")));
    }

    @Test
    public void testSearch_whenRequestMatch_thenReturnsFullMatchingResult() {
        Searchable searchable1 = mock(Searchable.class);
        Mockito.when(searchable1.getSearchTerm()).thenReturn("product1");
        Searchable searchable2 = mock(Searchable.class);
        Mockito.when(searchable2.getSearchTerm()).thenReturn("product2");
        Searchable searchable3 = mock(Searchable.class);
        Mockito.when(searchable3.getSearchTerm()).thenReturn("product1");
        Mockito.when(storageService.getAllSearchables()).thenReturn(List.of(searchable1, searchable2, searchable3));

        List<SearchResult> result = searchService.search("product1");

        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result.stream()
                .allMatch(e -> e.getTitle().equals("product1")));
    }

    @Test
    public void testSearch_whenNullRequest_thenReturnsEmptyList() {
        Mockito.when(storageService.getAllSearchables()).thenReturn(List.of());
        List<SearchResult> result = searchService.search(null);
        Assertions.assertTrue(result.isEmpty());
    }

}
