package ToPdf;

import Model.DataModel;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.stream.Stream;

public class PDFGenerator {
    public void generatePDF(String filePath, DataModel dataModel) {
        Document document = new Document();
        try {
            PdfWriter.getInstance(document, new FileOutputStream(filePath));
            document.open();

            BaseFont bf = BaseFont.createFont("arial.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
            Font font = new Font(bf, 12);

            document.add(new Paragraph("", font));

            PdfPTable table = new PdfPTable(9);
            table.setWidthPercentage(100);
            table.setSpacingBefore(10f);
            table.setSpacingAfter(10f);

            addTableHeader(table, font);

            addRowToTable(table, dataModel, font);

            document.add(table);
            document.close();
            System.out.println("PDF created successfully!");
        } catch (DocumentException | IOException e) {
            e.printStackTrace();
        }
    }

    private void addTableHeader(PdfPTable table, Font font) {
        Stream.of("Date",
                        "Average AQI",
                        "Region",
                        "City",
                        "Temperature",
                        "Humidity",
                        "NO2 Level",
                        "PM10 Level",
                        "O3 Level"
                ).forEach(columnTitle -> {
                    PdfPCell header = new PdfPCell(new Paragraph(columnTitle, font));
                    header.setHorizontalAlignment(Element.ALIGN_CENTER);
                    table.addCell(header);
                });
    }

    private void addRowToTable(PdfPTable table, DataModel dataModel, Font font) {
        table.addCell(new PdfPCell(new Paragraph(dataModel.getTimestamp(), font)));
        table.addCell(new PdfPCell(new Paragraph(String.valueOf(dataModel.getAverageAQI()), font)));
        table.addCell(new PdfPCell(new Paragraph(dataModel.getSelectedRegion(), font)));
        table.addCell(new PdfPCell(new Paragraph(dataModel.getSelectedCity(), font)));
        table.addCell(new PdfPCell(new Paragraph(String.valueOf(dataModel.getTemperature()), font)));
        table.addCell(new PdfPCell(new Paragraph(String.valueOf(dataModel.getHumidity()), font)));
        table.addCell(new PdfPCell(new Paragraph(String.valueOf(dataModel.getNo2Level()), font)));
        table.addCell(new PdfPCell(new Paragraph(String.valueOf(dataModel.getPm10Level()), font)));
        table.addCell(new PdfPCell(new Paragraph(String.valueOf(dataModel.getO3Level()), font)));
    }
}
