package com.library.gui;

import com.library.model.User;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private final JPanel contentPanel;
    private final CardLayout cardLayout;

    public MainFrame(User user) {

        setTitle(
                "Library Management System - "
                        + user.getUsername()
        );

        setSize(1200, 750);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        cardLayout = new CardLayout();

        contentPanel =
                new JPanel(cardLayout);

        contentPanel.add(
                new DashboardPanel(),
                "DASHBOARD"
        );

        contentPanel.add(
                new BookPanel(),
                "BOOKS"
        );

        contentPanel.add(
                new MemberPanel(),
                "MEMBERS"
        );

        contentPanel.add(
                new TransactionPanel(),
                "TRANSACTIONS"
        );

        contentPanel.add(
                new ReportPanel(),
                "REPORTS"
        );

        add(
                createNavigationPanel(user),
                BorderLayout.WEST
        );

        add(
                contentPanel,
                BorderLayout.CENTER
        );

        cardLayout.show(
                contentPanel,
                "DASHBOARD"
        );
    }

    private JPanel createNavigationPanel(
            User user) {

        JPanel panel = new JPanel();

        panel.setLayout(
                new BoxLayout(
                        panel,
                        BoxLayout.Y_AXIS
                )
        );

        panel.setPreferredSize(
                new Dimension(220, 0)
        );

        JLabel title =
                new JLabel("LIBRARY SYSTEM");

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        title.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel userLabel =
                new JLabel(
                        "User: "
                                + user.getUsername()
                );

        userLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JButton dashboardButton =
                createButton("Dashboard");

        JButton bookButton =
                createButton("Books");

        JButton memberButton =
                createButton("Members");

        JButton transactionButton =
                createButton("Borrow / Return");

        JButton reportButton =
                createButton("Reports");

        JButton logoutButton =
                createButton("Logout");

        dashboardButton.addActionListener(
                event ->
                        cardLayout.show(
                                contentPanel,
                                "DASHBOARD"
                        )
        );

        bookButton.addActionListener(
                event ->
                        cardLayout.show(
                                contentPanel,
                                "BOOKS"
                        )
        );

        memberButton.addActionListener(
                event ->
                        cardLayout.show(
                                contentPanel,
                                "MEMBERS"
                        )
        );

        transactionButton.addActionListener(
                event ->
                        cardLayout.show(
                                contentPanel,
                                "TRANSACTIONS"
                        )
        );

        reportButton.addActionListener(
                event ->
                        cardLayout.show(
                                contentPanel,
                                "REPORTS"
                        )
        );

        logoutButton.addActionListener(
                event -> {

                    dispose();

                    new LoginFrame()
                            .setVisible(true);
                }
        );

        panel.add(Box.createVerticalStrut(30));
        panel.add(title);
        panel.add(Box.createVerticalStrut(10));
        panel.add(userLabel);
        panel.add(Box.createVerticalStrut(30));

        panel.add(dashboardButton);
        panel.add(Box.createVerticalStrut(10));

        panel.add(bookButton);
        panel.add(Box.createVerticalStrut(10));

        panel.add(memberButton);
        panel.add(Box.createVerticalStrut(10));

        panel.add(transactionButton);
        panel.add(Box.createVerticalStrut(10));

        panel.add(reportButton);

        panel.add(Box.createVerticalGlue());

        panel.add(logoutButton);

        panel.add(Box.createVerticalStrut(30));

        return panel;
    }

    private JButton createButton(
            String text) {

        JButton button =
                new JButton(text);

        button.setMaximumSize(
                new Dimension(
                        190,
                        45
                )
        );

        button.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        return button;
    }
}