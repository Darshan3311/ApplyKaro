package com.applykaro.zidio_internship.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.applykaro.zidio_internship.services.AnalyticService;
import com.applykaro.zidio_internship.dtos.ApplicationTrackDTO;
import com.applykaro.zidio_internship.dtos.DashBoardDTO;

@RestController
@RequestMapping("/api/dashboard")
public class AnalyticsController {

    @Autowired
    private AnalyticService analyticService;

    @GetMapping("/summary")
    public ResponseEntity<DashBoardDTO> getSummary() {
        return ResponseEntity.ok(analyticService.getSummary());
    }

    @GetMapping("/applications/weekly")
    public ResponseEntity<List<ApplicationTrackDTO>> getWeeklyTrackers() {
        return ResponseEntity.ok(analyticService.getWeeklyApplicationsTracker());
    }
}
