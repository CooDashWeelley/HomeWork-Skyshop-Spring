package org.skypro.SkyShop.model.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.SkyShop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public class Article implements Searchable, Comparable<Searchable> {
    private final String title;
    private final UUID id;
    private final String contentType = "Article";

    public Article(String title, UUID id) {
        this.title = title;
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    @JsonIgnore
    public String getContentType() {
        return contentType;
    }

    @Override
    public String toString() {
        return contentType
                + "title: " + title;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Article article = (Article) o;
        return Objects.equals(title, article.getTitle());
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    @JsonIgnore
    public String getSearchTerm() {
        return title;
    }

    @Override
    public int compareTo(Searchable o) {
        return title.compareTo(o.getSearchTerm());
    }

    @Override
    @JsonIgnore
    public UUID getId() {
        return this.id;
    }
}
