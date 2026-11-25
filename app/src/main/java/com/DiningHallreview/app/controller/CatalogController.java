
package com.DiningHallreview.app.controller;

import com.DiningHallreview.app.dto.CatalogDto;
import com.DiningHallreview.app.service.CatalogService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CatalogController {

    private final CatalogService catalogService;

    public CatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping("/catalog")
    public CatalogDto getCatalog() {
        return catalogService.getCatalog();
    }
}

