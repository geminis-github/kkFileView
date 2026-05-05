package cn.keking;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class XlsxPreviewUiControlTests {

    @Test
    void shouldHidePreviewOnlyPanelsAfterLuckysheetCreate() throws IOException {
        String xlsxIndex = readResource("/static/xlsx/index.html");

        assertTrue(xlsxIndex.contains("hidePreviewOnlyUi"));
        assertTrue(xlsxIndex.contains(".luckysheet-work-area.luckysheet-noselected-text"));
        assertTrue(xlsxIndex.contains("#button-area"));
    }

    @Test
    void shouldNotRegisterUnsupportedLuckysheetPluginsInStaticXlsxPreview() throws IOException {
        String xlsxIndex = readResource("/static/xlsx/index.html");

        assertTrue(xlsxIndex.contains("window.luckysheet.create"));
        assertFalse(xlsxIndex.contains("plugins:"));
    }

    private String readResource(String resourcePath) throws IOException {
        try (InputStream inputStream = getClass().getResourceAsStream(resourcePath)) {
            assertNotNull(inputStream);
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
