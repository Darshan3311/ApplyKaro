package com.applykaro.zidio_internship.security;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;

import com.applykaro.zidio_internship.entities.PaidSubscription;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

public class InvoiceGenerator {

    public static ByteArrayInputStream generateInvoice(PaidSubscription sub) {

        Document doc = new Document();

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {

            PdfWriter.getInstance(doc, out);
            doc.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            Paragraph title = new Paragraph("Subscription Invoice", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            doc.add(title);
            doc.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(2);

            table.setWidthPercentage(80);
            table.setSpacingBefore(20);

            table.addCell("Subscription ID");
            table.addCell(sub.getId().toString());

            table.addCell("Recruiter Id");
            table.addCell(sub.getRecruiterId() != null ? sub.getRecruiterId().toString() : "N/A");

            table.addCell("Employee ID");
            table.addCell(sub.getEmployeeId() != null ? sub.getEmployeeId().toString() : "N/A");

            table.addCell("Plan ID");
            table.addCell(sub.getPlanId().toString());

            table.addCell("Amount");
            table.addCell(sub.getAmount().toString());

            table.addCell("Currency");
            table.addCell(sub.getCurrency());

            table.addCell("Payment Status");
            table.addCell(sub.getPaymentStatus().toString());

            table.addCell("Start Date");
            table.addCell(sub.getStartDate().format(DateTimeFormatter.ISO_DATE));

            table.addCell("End Date");
            table.addCell(sub.getEndDate().format(DateTimeFormatter.ISO_DATE));

            doc.add(table);
            doc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ByteArrayInputStream(out.toByteArray());
    }
}
