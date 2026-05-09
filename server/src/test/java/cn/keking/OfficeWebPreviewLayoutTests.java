package cn.keking;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OfficeWebPreviewLayoutTests {

    @Test
    void shouldHidePreviewOnlyPanelsAndLetWorkbookFillTopArea() throws IOException {
        String officeWebTemplate = readResource("/web/officeweb.ftl");

        assertTrue(officeWebTemplate.contains("id=\"button-area\""));
        assertTrue(officeWebTemplate.contains("id=\"luckysheet\""));
        assertTrue(officeWebTemplate.contains("hidePreviewOnlyPanels"));
        assertTrue(officeWebTemplate.contains(".luckysheet-work-area.luckysheet-noselected-text"));
        assertTrue(officeWebTemplate.contains("display = 'none'"));
        assertTrue(officeWebTemplate.contains("showinfobar: false"));
        assertTrue(officeWebTemplate.contains("showtoolbar: false"));
        assertTrue(officeWebTemplate.contains("showsheetbar: false"));
        assertTrue(officeWebTemplate.contains("showstatisticBar: false"));
        assertTrue(officeWebTemplate.contains("sheetBottomConfig: false"));
        assertTrue(officeWebTemplate.contains("enableAddBackTop: false"));
        assertTrue(officeWebTemplate.contains("normalizeGridContainerLayout"));
        assertTrue(officeWebTemplate.contains("root.style.setProperty('top', '-' + offsetTop + 'px', 'important')"));
        assertTrue(officeWebTemplate.contains("root.style.setProperty('height', 'calc(100% + ' + offsetTop + 'px)', 'important')"));
        assertFalse(officeWebTemplate.contains("#luckysheet .luckysheet-grid-container.luckysheet-scrollbars-enabled"));
        assertFalse(officeWebTemplate.contains("#luckysheet .luckysheet-grid-window-2"));
    }

    private String readResource(String resourcePath) throws IOException {
        try (InputStream inputStream = getClass().getResourceAsStream(resourcePath)) {
            assertNotNull(inputStream);
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
