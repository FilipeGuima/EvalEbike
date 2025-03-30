package be.kdg.evalebike.controllers.mvc.viewModels;

import be.kdg.evalebike.domain.Technician;
import be.kdg.evalebike.domain.WorkShop;

import java.time.LocalDate;

public record TestReportViewModel (
        Long reportId,
        Technician technician,
        int totalScore,
        LocalDate date,
        WorkShop workShop
){
}
