package org.skypro.SkyShop.model.search;

import java.util.UUID;

public interface Searchable {
    String getSearchTerm();

    int compareTo(Searchable o);

    UUID getId ();

    String getContentType();
}
