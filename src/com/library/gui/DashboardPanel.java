package com.library.gui;

import com.library.service.ReportService;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {

    private final ReportService reportService;

    private final JLabel booksLabel;
    private final JLabel membersLabel;
    private final JLabel borrowedLabel;
    private final JLabel overdueLabel;

    public DashboardPanel() {

        reportService =
                new ReportService();

        setLayout(
                new BorderLayout()
        );

        JLabel title =
                new JLabel(
                        "Library Dashboard",
                        SwingConstants.CENTER
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        add(
                title,
                BorderLayout.NORTH
        );

        JPanel statisticsPanel =
                new JPanel(
                        new GridLayout(
                                2,
                                2,
                                20,
                                20
                        )
                );

        statisticsPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        50,
                        50,
                        50,
                        50
                )
        );

        booksLabel =
                createStatisticLabel();

        membersLabel =
                createStatisticLabel();

        borrowedLabel =
                createStatisticLabel();

        overdueLabel =
                createStatisticLabel();

        statisticsPanel.add(
                createCard(
                        "Total Books",
                        booksLabel
                )
        );

        statisticsPanel.add(
                createCard(
                        "Total Members",
                        membersLabel
                )
        );

        statisticsPanel.add(
                createCard(
                        "Borrowed Books",
                        borrowedLabel
                )
        );

        statisticsPanel.add(
                createCard(
                        "Overdue Books",
                        overdueLabel
                )
        );

        add(
                statisticsPanel,
                BorderLayout.CENTER
        );

        JButton refreshButton =
                new JButton(
                        "Refresh Dashboard"
                );

        refreshButton.addActionListener(
                event -> loadStatistics()
        );

        add(
                refreshButton,
                BorderLayout.SOUTH
        );

        loadStatistics();
    }

    private JLabel createStatisticLabel() {

        JLabel label =
                new JLabel(
                        "0",
                        SwingConstants.CENTER
                );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        32
                )
        );

        return label;
    }

    private JPanel createCard(
            String title,
            JLabel valueLabel) {

        JPanel panel =
                new JPanel(
                        new BorderLayout()
                );

        panel.setBorder(
                BorderFactory.createTitledBorder(
                        title
                )
        );

        panel.add(
                valueLabel,
                BorderLayout.CENTER
        );

        return panel;
    }

    private void loadStatistics() {

        booksLabel.setText(
                String.valueOf(
                        reportService
                                .getTotalBooks()
                )
        );

        membersLabel.setText(
                String.valueOf(
                        reportService
                                .getTotalMembers()
                )
        );

        borrowedLabel.setText(
                String.valueOf(
                        reportService
                                .getBorrowedBooks()
                )
        );

        overdueLabel.setText(
                String.valueOf(
                        reportService
                                .getOverdueBooks()
                )
        );
    }
}