package org.skypro.SkyShop.model.search;

import java.util.Objects;
import java.util.UUID;

public class SearchResult {
    private final UUID id;
    private final String title;
    private final String contentType;

    public SearchResult (String title, UUID id, String contentType) {
        this.title = title;
        this.id = id;
        this.contentType = contentType;
    }

    public static SearchResult fromSearchable (Searchable searchable) {
        return new SearchResult(
                searchable.getSearchTerm(),
                searchable.getId(),
                searchable.getContentType()
        );
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContentType() {
        return contentType;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SearchResult that = (SearchResult) o;
        return Objects.equals(id, that.id) && Objects.equals(title, that.title) && Objects.equals(contentType, that.contentType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, contentType);
    }

    @Override
    public String toString() {
        return "SearchResult{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", contentType='" + contentType + '\'' +
                '}';
    }
}
