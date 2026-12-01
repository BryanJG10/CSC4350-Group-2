package com.DiningHallreview.app.service;

import com.DiningHallreview.app.domain.DiningHall;
import com.DiningHallreview.app.domain.MenuItem;
import com.DiningHallreview.app.domain.Review;
import com.DiningHallreview.app.domain.Station;
import com.DiningHallreview.app.mapper.CatalogMapper;
import com.DiningHallreview.app.repository.HallRepository;
import com.DiningHallreview.app.repository.MenuItemRepository;
import com.DiningHallreview.app.repository.ReviewRepository;
import com.DiningHallreview.app.repository.StationRepository;
import com.DiningHallreview.app.web.dto.CatalogResponse;
import com.DiningHallreview.app.web.dto.HallDto;
import com.DiningHallreview.app.web.dto.MenuItemDto;
import com.DiningHallreview.app.web.dto.ReviewDto;
import com.DiningHallreview.app.web.dto.StationDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * CatalogService.java
 *
 * Builds the one response the menu page loads. Everything happens inside one
 * read only transaction: the rows are read, mapped, and released together, so
 * the lazy references to halls and stations are still there when the mapper
 * asks for them.
 *
 * The controller for this is not written yet. GET /api/catalog just needs to
 * call getCatalog() and return the result.
 */
@Service
public class CatalogService {

    private final HallRepository hallRepository;
    private final StationRepository stationRepository;
    private final MenuItemRepository menuItemRepository;
    private final ReviewRepository reviewRepository;
    private final CatalogMapper mapper;

    public CatalogService(HallRepository hallRepository,
                          StationRepository stationRepository,
                          MenuItemRepository menuItemRepository,
                          ReviewRepository reviewRepository,
                          CatalogMapper mapper) {
        this.hallRepository = hallRepository;
        this.stationRepository = stationRepository;
        this.menuItemRepository = menuItemRepository;
        this.reviewRepository = reviewRepository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public CatalogResponse getCatalog() {
        List<HallDto> halls = hallRepository.findAll().stream().map(mapper::toDto).toList();
        List<StationDto> stations = stationRepository.findAll().stream().map(mapper::toDto).toList();
        List<MenuItemDto> items = menuItemRepository.findAll().stream().map(mapper::toDto).toList();
        List<ReviewDto> reviews = reviewRepository.findAll().stream().map(mapper::toDto).toList();

        return new CatalogResponse(halls, stations, items, reviews);
    }
}
