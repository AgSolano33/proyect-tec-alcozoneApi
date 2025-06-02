package com.alcozone.application.usecase.widget;

import com.alcozone.application.dto.widget.WidgetFiltersDTO;
import com.alcozone.application.service.WidgetService;
import com.alcozone.domain.repository.WidgetRepository;
import com.alcozone.infrastructure.dto.widget.MonthlyAccidentsDTO;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class MonthlyAccidentsUseCase {
    @Inject
    WidgetService widgetService;

    public List<MonthlyAccidentsDTO> getMonthlyAccident(WidgetFiltersDTO filters) {
        return widgetService.getMonthlyAccident(filters);
    }
}
