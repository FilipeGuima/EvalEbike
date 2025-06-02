package be.kdg.evalebike.services;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
public class QRCodeService {

    private final String appBaseUrl;

    public QRCodeService(@Value("https://evalebikeproject.duckdns.org") String appBaseUrl) {

        if (appBaseUrl != null && appBaseUrl.endsWith("/")) {
            this.appBaseUrl = appBaseUrl.substring(0, appBaseUrl.length() - 1);
        } else {
            this.appBaseUrl = appBaseUrl;
        }
    }

    public byte[] generateQRCodeForBikeReportsList(Long bikeId) {
        if (this.appBaseUrl == null) {
            System.err.println("ERROR: Application base URL (app.base-url) is not configured. QR Code will not be correct.");
            throw new IllegalStateException("Application base URL (app.base-url) is not configured. Cannot generate QR code.");
        }
        String bikeReportsUrl = this.appBaseUrl + "/bikes/" + bikeId + "/reports";
        return generateQRCodeImage(bikeReportsUrl, 250, 250); // Default width and height
    }

    private byte[] generateQRCodeImage(String url, int width, int height) {
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        try {
            BitMatrix bitMatrix = qrCodeWriter.encode(url, BarcodeFormat.QR_CODE, width, height);
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);
            return outputStream.toByteArray();
        } catch (WriterException | IOException e) {
            System.err.println("Error generating QR code for URL: '" + url + "'. Exception: " + e.getMessage());
            throw new RuntimeException("Error generating QR code", e);
        }
    }
}