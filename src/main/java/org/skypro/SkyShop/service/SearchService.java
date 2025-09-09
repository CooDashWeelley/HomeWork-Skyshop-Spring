package org.skypro.SkyShop.service;

import org.skypro.SkyShop.model.search.SearchResult;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchService {
    private final StorageService storageService;

    public SearchService(StorageService storageService) {
        this.storageService = storageService;
    }

    public List<SearchResult> search(String searchRequest) {
        return storageService.getAllSearchables().stream()
                .filter(e -> e.getSearchTerm().contains(searchRequest))
                .map(SearchResult::fromSearchable)
                .toList();
    }
}
