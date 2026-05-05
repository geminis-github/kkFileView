package cn.keking;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PdfPreviewUiControlTests {

    @Test
    void shouldExposeSidebarToggleDisableFlagInPdfTemplate() throws IOException {
        String pdfTemplate = readResource("/web/pdf.ftl");

        assertTrue(pdfTemplate.contains("hidesidebartoggle=${pdfSidebarToggleDisable}"));
        assertTrue(pdfTemplate.contains("pdfSidebarToggleDisable === 'true' ? '#page=1' : '#page=1&pagemode=thumbs'"));
        assertTrue(pdfTemplate.contains("url.startsWith('http://127.0.0.1:39966/')"));
    }

    @Test
    void shouldReadSidebarToggleDisableParameterInViewerScript() throws IOException {
        String viewerScript = readResource("/static/pdfjs/web/viewer.mjs");

        assertTrue(viewerScript.contains("params.get(\"hidesidebartoggle\")"));
        assertTrue(viewerScript.contains("viewsManagerToggleButton"));
    }

    @Test
    void shouldDeclarePdfSidebarToggleDisableProperty() throws IOException {
        String properties = readResource("/application.properties");

        assertTrue(properties.contains("pdf.sidebar.toggle.disable = ${KK_PDF_SIDEBAR_TOGGLE_DISABLE:false}"));
    }

    private String readResource(String resourcePath) throws IOException {
        try (InputStream inputStream = getClass().getResourceAsStream(resourcePath)) {
            assertNotNull(inputStream);
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
