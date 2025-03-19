package be.kdg.evalebike.controllers.api;

import be.kdg.evalebike.services.EBikeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ebike")
public class EBikesController {
    private final EBikeService ebikeService;

    public EBikesController(EBikeService ebikeService) {
        this.ebikeService = ebikeService;
    }

    //@GetMapping("/{customerid}")
}
