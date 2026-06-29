package com.ssams.gui;

import com.ssams.service.ReportService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;



public class ReportFrame extends JFrame {

    private JComboBox<String> cmbReportType;

    private JButton btnLoad;
    private JButton btnExportCSV;
    private JButton btnExportPDF;
    private JButton btnClose;

    private JTable table;

    private DefaultTableModel model;
    private ReportService service = new ReportService();


    public ReportFrame() {

        setTitle("Reports");

        setSize(900, 600);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        // =====================================
        // Top Panel
        // =====================================

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        topPanel.add(new JLabel("Report Type"));

        cmbReportType = new JComboBox<>();

        cmbReportType.addItem("Student Report");
        cmbReportType.addItem("Course Report");
        cmbReportType.addItem("Assignment Report");

        topPanel.add(cmbReportType);

        btnLoad = new JButton("Load Report");

        topPanel.add(btnLoad);

        add(topPanel, BorderLayout.NORTH);

        // =====================================
        // JTable
        // =====================================

        model = new DefaultTableModel();

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        // =====================================
        // Bottom Buttons
        // =====================================

        JPanel bottomPanel = new JPanel();

        btnExportCSV = new JButton("Export CSV");

        btnExportPDF = new JButton("Export PDF");

        btnClose = new JButton("Close");

        bottomPanel.add(btnExportCSV);

        bottomPanel.add(btnExportPDF);

        bottomPanel.add(btnClose);

        add(bottomPanel, BorderLayout.SOUTH);

        // =====================================
        // Events
        // =====================================

        btnLoad.addActionListener(e -> loadReport());

        btnExportCSV.addActionListener(e -> exportCSV());

        btnExportPDF.addActionListener(e -> exportPDF());

        btnClose.addActionListener(e -> dispose());

        setVisible(true);

    }

    // =====================================
    // Load Report
    // =====================================

    private void loadReport() {

        String report = cmbReportType.getSelectedItem().toString();

        switch (report) {

            case "Student Report":

                table.setModel(service.getStudentReport());

                break;

            case "Course Report":

                table.setModel(service.getCourseReport());

                break;

            case "Assignment Report":

                table.setModel(service.getAssignmentReport());

                break;

        }

    }

    // =====================================
    // Export CSV
    // =====================================

    private void exportCSV() {

        if (table.getRowCount() == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "There is no data to export.");

            return;

        }

        JFileChooser chooser = new JFileChooser();

        chooser.setSelectedFile(new File("Report.csv"));

        int option = chooser.showSaveDialog(this);

        if (option != JFileChooser.APPROVE_OPTION) {

            return;

        }

        File file = chooser.getSelectedFile();

        try (FileWriter writer = new FileWriter(file)) {

            // Write column headers
            for (int i = 0; i < table.getColumnCount(); i++) {

                writer.write(table.getColumnName(i));

                if (i < table.getColumnCount() - 1) {

                    writer.write(",");

                }

            }

            writer.write("\n");

            // Write rows
            for (int row = 0; row < table.getRowCount(); row++) {

                for (int col = 0; col < table.getColumnCount(); col++) {

                    Object value = table.getValueAt(row, col);

                    writer.write(value == null ? "" : value.toString());

                    if (col < table.getColumnCount() - 1) {

                        writer.write(",");

                    }

                }

                writer.write("\n");

            }

            JOptionPane.showMessageDialog(
                    this,
                    "CSV exported successfully!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error exporting CSV:\n" + e.getMessage());

        }

    }

    // =====================================
    // Export PDF
    // =====================================

    private void exportPDF() {

        if (table.getRowCount() == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "There is no data to export.");

            return;

        }

        JFileChooser chooser = new JFileChooser();

        chooser.setSelectedFile(new File("Report.pdf"));

        int option = chooser.showSaveDialog(this);

        if (option != JFileChooser.APPROVE_OPTION) {

            return;

        }

        try {

            Document document = new Document(PageSize.A4.rotate());

            PdfWriter.getInstance(
                    document,
                    new FileOutputStream(
                            chooser.getSelectedFile()));

            document.open();

            com.itextpdf.text.Font titleFont = FontFactory.getFont(
                    FontFactory.HELVETICA_BOLD,
                    18);

            Paragraph title = new Paragraph(
                    "SMART STUDENT ASSIGNMENT SUBMISSION MANAGEMENT SYSTEM",
                    titleFont);

            title.setAlignment(Element.ALIGN_CENTER);

            document.add(title);

            document.add(new Paragraph(" "));

            String reportName = cmbReportType.getSelectedItem().toString();

            com.itextpdf.text.Paragraph reportTitle = new com.itextpdf.text.Paragraph(
                    reportName,
                    FontFactory.getFont(
                            FontFactory.HELVETICA_BOLD,
                            14));

            reportTitle.setAlignment(Element.ALIGN_CENTER);

            document.add(reportTitle);

            document.add(new Paragraph(" "));

            document.add(new Paragraph(
                    "Generated: " +
                            LocalDateTime.now().format(
                                    DateTimeFormatter.ofPattern(
                                            "dd MMMM yyyy HH:mm:ss"))));

            document.add(new Paragraph(" "));

            PdfPTable pdfTable = new PdfPTable(table.getColumnCount());

            pdfTable.setWidthPercentage(100);

            // Headers

            for (int i = 0; i < table.getColumnCount(); i++) {

                PdfPCell cell = new PdfPCell(
                        new Phrase(
                                table.getColumnName(i)));

                cell.setHorizontalAlignment(
                        Element.ALIGN_CENTER);

                pdfTable.addCell(cell);

            }

            // Data

            for (int row = 0; row < table.getRowCount(); row++) {

                for (int col = 0; col < table.getColumnCount(); col++) {

                    Object value = table.getValueAt(row, col);

                    pdfTable.addCell(
                            value == null ? "" : value.toString());

                }

            }

            document.add(pdfTable);

            document.close();

            JOptionPane.showMessageDialog(
                    this,
                    "PDF exported successfully!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

        }

    }

}