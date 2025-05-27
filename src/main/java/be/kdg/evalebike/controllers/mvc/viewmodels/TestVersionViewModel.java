package be.kdg.evalebike.controllers.mvc.viewmodels;

import be.kdg.evalebike.domain.Technician;
import be.kdg.evalebike.domain.WorkShop;

import java.time.LocalDate;

public record TestVersionViewModel(
        Long testId,
        Technician technician,
        LocalDate date,
        WorkShop workShop
){
}
