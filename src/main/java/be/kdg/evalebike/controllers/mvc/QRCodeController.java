package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.services.QRCodeService;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // Import Model
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class QRCodeController {
    private final QRCodeService qrCodeService;

    public QRCodeController(QRCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    @GetMapping(value = "/qr/bike/{bikeId}/image", produces = MediaType.IMAGE_PNG_VALUE)
    @ResponseBody
    public byte[] generateQRCodeForBikeImage(@PathVariable Long bikeId) {
        return qrCodeService.generateQRCodeForBikeReportsList(bikeId);
    }

    @GetMapping("/qr/bike/{bikeId}")
    public String showPrintableQRCodePage(@PathVariable Long bikeId, Model model) {
        model.addAttribute("bikeId", bikeId);
        model.addAttribute("qrCodeImageUrl", "/qr/bike/" + bikeId + "/image");
        return "qrcode/printQRCode";
    }
}