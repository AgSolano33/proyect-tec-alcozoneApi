package com.alcozone.application.service;

import com.alcozone.domain.models.Widget;
import com.alcozone.domain.repository.WidgetRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class WidgetService {

    @Inject
    WidgetRepository widgetRepository;

    public List<Widget> findAll() {
        return widgetRepository.findAll();
    }

    public Widget save(Widget widget) {
        return widgetRepository.save(widget);
    }

    public void deleteByUuid(String uuid) {
        widgetRepository.deleteByUuid(uuid);
    }
}
