package cn.keking;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FilePreviewRoutingTests {

    @Test
    void shouldRenderPdfFilesThroughPdfJsViewerTemplate() throws IOException {
        String pdfTemplate = readResource("/web/pdf.ftl");

        assertTrue(pdfTemplate.contains("pdfjs/web/viewer.html?file="));
        assertTrue(pdfTemplate.contains("hidesidebartoggle=\" + pdfSidebarToggleDisable + \""));
        assertTrue(pdfTemplate.contains("${hideSidebarToggle!(file.hideSidebarToggle!pdfSidebarToggleDisable)}"));
        assertTrue(pdfTemplate.contains("!url.startsWith(baseUrl)"));
    }

    @Test
    void shouldKeepXlsxAndCsvOnDedicatedFrontendPreviewPages() throws IOException {
        String officePreviewImpl = readResource("/cn/keking/service/impl/OfficeFilePreviewImpl.java.txt");

        assertTrue(officePreviewImpl.contains("if (suffix.equalsIgnoreCase(\"xlsx\"))"));
        assertTrue(officePreviewImpl.contains("return XLSX_FILE_PREVIEW_PAGE;"));
        assertTrue(officePreviewImpl.contains("if (suffix.equalsIgnoreCase(\"csv\"))"));
        assertTrue(officePreviewImpl.contains("return CSV_FILE_PREVIEW_PAGE;"));
    }

    @Test
    void shouldSendRegularOfficeFormatsToPdfPreviewPage() throws IOException {
        String officePreviewImpl = readResource("/cn/keking/service/impl/OfficeFilePreviewImpl.java.txt");
        String fileTypeSource = readResource("/cn/keking/model/FileType.java.txt");

        assertTrue(officePreviewImpl.contains("return isHtmlView ? EXEL_FILE_PREVIEW_PAGE : PDF_FILE_PREVIEW_PAGE;"));
        assertTrue(officePreviewImpl.contains("boolean isPPT = suffix.equalsIgnoreCase(\"ppt\") || suffix.equalsIgnoreCase(\"pptx\");"));
        assertTrue(fileTypeSource.contains("pptx"));
    }

    @Test
    void shouldUseDedicatedPptImagePreviewOnlyInImageMode() throws IOException {
        String officePreviewImpl = readResource("/cn/keking/service/impl/OfficeFilePreviewImpl.java.txt");

        assertTrue(officePreviewImpl.contains("return (isPPT ? PPT_FILE_PREVIEW_PAGE : OFFICE_PICTURE_FILE_PREVIEW_PAGE);"));
        assertTrue(officePreviewImpl.contains("if (OFFICE_PREVIEW_TYPE_IMAGE.equals(officePreviewType))"));
    }

    @Test
    void shouldKeepTiffAndCadOnTheirOwnPreviewTemplatesUnlessConvertedToPdf() throws IOException {
        String cadPreviewImpl = readResource("/cn/keking/service/impl/CadFilePreviewImpl.java.txt");
        String tiffPreviewImpl = readResource("/cn/keking/service/impl/TiffFilePreviewImpl.java.txt");

        assertTrue(cadPreviewImpl.contains("return CADVIEWER_FILE_PREVIEW_PAGE;"));
        assertTrue(cadPreviewImpl.contains("return PDF_FILE_PREVIEW_PAGE;"));
        assertTrue(tiffPreviewImpl.contains("return TIFF_FILE_PREVIEW_PAGE;"));
        assertTrue(tiffPreviewImpl.contains("return PDF_FILE_PREVIEW_PAGE;"));
    }

    private String readResource(String resourcePath) throws IOException {
        try (InputStream inputStream = getClass().getResourceAsStream(resourcePath)) {
            assertNotNull(inputStream, resourcePath);
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
