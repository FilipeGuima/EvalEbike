package be.kdg.evalebike.controllers.mvc;

import be.kdg.evalebike.services.QRCodeService;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class QRCodeController {
    private final QRCodeService qrCodeService;

    public QRCodeController(QRCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    @GetMapping(value = "/qr/{testId}", produces = MediaType.IMAGE_PNG_VALUE)
    @ResponseBody
    public byte[] generateQRCode(@PathVariable Long testId) {
        return qrCodeService.generateQRCode(testId);
    }

    @GetMapping("/qr/test")
    public String testPage() {
        return "qr-test";
    }
}