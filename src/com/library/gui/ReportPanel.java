package com.library.gui;

import com.library.service.ReportService;

import javax.swing.*;
import java.awt.*;

public class ReportPanel extends JPanel {

    private final ReportService reportService;

    private final JTextArea reportArea;

    public ReportPanel() {

        reportService =
                new ReportService();

        setLayout(
                new BorderLayout()
        );

        JLabel heading =
                new JLabel(
                        "Library Reports",
                        SwingConstants.CENTER
                );

        heading.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        add(
                heading,
                BorderLayout.NORTH
        );

        reportArea =
                new JTextArea();

        reportArea.setEditable(false);

        reportArea.setFont(
                new Font(
                        Font.MONOSPACED,
                        Font.PLAIN,
                        16
                )
        );

        add(
                new JScrollPane(reportArea),
                BorderLayout.CENTER
        );

        JPanel buttonPanel =
                new JPanel();

        JButton summaryButton =
                new JButton(
                        "Library Summary"
                );

        JButton overdueButton =
                new JButton(
                        "Overdue Report"
                );

        JButton availabilityButton =
                new JButton(
                        "Availability Report"
                );

        buttonPanel.add(summaryButton);
        buttonPanel.add(overdueButton);
        buttonPanel.add(availabilityButton);

        add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        summaryButton.addActionListener(
                event -> showSummary()
        );

        overdueButton.addActionListener(
                event -> showOverdueReport()
        );

        availabilityButton.addActionListener(
                event -> showAvailabilityReport()
        );

        showSummary();
    }

    private void showSummary() {

        String report =
                """
                ==============================
                     LIBRARY SUMMARY REPORT
                ==============================

                Total Books       : %d
                Total Members     : %d
                Borrowed Books    : %d
                Overdue Books     : %d

                ==============================
                """
                        .formatted(
                                reportService
                                        .getTotalBooks(),

                                reportService
                                        .getTotalMembers(),

                                reportService
                                        .getBorrowedBooks(),

                                reportService
                                        .getOverdueBooks()
                        );

        reportArea.setText(report);
    }

    private void showOverdueReport() {

        reportArea.setText(
                reportService
                        .generateOverdueReport()
        );
    }

    private void showAvailabilityReport() {

        reportArea.setText(
                reportService
                        .generateAvailabilityReport()
        );
    }
}