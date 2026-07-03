package com.library.gui;

import com.library.dao.MemberDAO;
import com.library.model.Member;
import com.library.util.ValidationUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MemberPanel extends JPanel {

    private final MemberDAO memberDAO;

    private final DefaultTableModel tableModel;
    private final JTable memberTable;

    private final JTextField memberIdField;
    private final JTextField nameField;
    private final JTextField emailField;
    private final JTextField phoneField;
    private final JTextField addressField;
    private final JComboBox<String> statusBox;
    private final JTextField searchField;

    public MemberPanel() {

        memberDAO = new MemberDAO();

        setLayout(new BorderLayout());

        JLabel heading =
                new JLabel(
                        "Member Management",
                        SwingConstants.CENTER
                );

        heading.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        add(heading, BorderLayout.NORTH);

        JPanel formPanel =
                new JPanel(
                        new GridLayout(
                                3,
                                4,
                                10,
                                10
                        )
                );

        memberIdField = new JTextField();
        nameField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();
        addressField = new JTextField();

        statusBox =
                new JComboBox<>(
                        new String[]{
                                "Active",
                                "Inactive"
                        }
                );

        formPanel.add(new JLabel("Member ID"));
        formPanel.add(memberIdField);

        formPanel.add(new JLabel("Name"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Email"));
        formPanel.add(emailField);

        formPanel.add(new JLabel("Phone"));
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Address"));
        formPanel.add(addressField);

        formPanel.add(new JLabel("Status"));
        formPanel.add(statusBox);

        JPanel buttonPanel =
                new JPanel();

        JButton addButton =
                new JButton("Add");

        JButton updateButton =
                new JButton("Update");

        JButton deleteButton =
                new JButton("Delete");

        JButton clearButton =
                new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        JPanel leftPanel =
                new JPanel(
                        new BorderLayout()
                );

        leftPanel.add(
                formPanel,
                BorderLayout.CENTER
        );

        leftPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        add(
                leftPanel,
                BorderLayout.WEST
        );

        String[] columns = {
                "ID",
                "Member ID",
                "Name",
                "Email",
                "Phone",
                "Address",
                "Status",
                "Join Date"
        };

        tableModel =
                new DefaultTableModel(
                        columns,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column) {

                        return false;
                    }
                };

        memberTable =
                new JTable(tableModel);

        add(
                new JScrollPane(memberTable),
                BorderLayout.CENTER
        );

        memberTable
                .getSelectionModel()
                .addListSelectionListener(
                        event -> {

                            if (!event.getValueIsAdjusting()) {

                                loadSelectedMember();
                            }
                        }
                );

        JPanel searchPanel =
                new JPanel();

        searchField =
                new JTextField(30);

        JButton searchButton =
                new JButton("Search");

        JButton refreshButton =
                new JButton("Refresh");

        searchPanel.add(
                new JLabel("Search:")
        );

        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);

        add(
                searchPanel,
                BorderLayout.SOUTH
        );

        addButton.addActionListener(
                event -> addMember()
        );

        updateButton.addActionListener(
                event -> updateMember()
        );

        deleteButton.addActionListener(
                event -> deleteMember()
        );

        clearButton.addActionListener(
                event -> clearFields()
        );

        searchButton.addActionListener(
                event -> searchMembers()
        );

        refreshButton.addActionListener(
                event -> loadMembers()
        );

        loadMembers();
    }

    private void addMember() {

        Member member =
                createMember();

        if (member == null) {
            return;
        }

        if (memberDAO.addMember(member)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Member added successfully!"
            );

            clearFields();
            loadMembers();
        }
    }

    private void updateMember() {

        int row =
                memberTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select a member first."
            );

            return;
        }

        Member member =
                createMember();

        if (member == null) {
            return;
        }

        member.setId(
                (Integer)
                        tableModel.getValueAt(
                                row,
                                0
                        )
        );

        if (memberDAO.updateMember(member)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Member updated successfully!"
            );

            clearFields();
            loadMembers();
        }
    }

    private void deleteMember() {

        int row =
                memberTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select a member first."
            );

            return;
        }

        int id =
                (Integer)
                        tableModel.getValueAt(
                                row,
                                0
                        );

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,
                        "Delete selected member?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

        if (confirm
                == JOptionPane.YES_OPTION
                && memberDAO.deleteMember(id)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Member deleted successfully!"
            );

            clearFields();
            loadMembers();
        }
    }

    private Member createMember() {

        String memberId =
                memberIdField
                        .getText()
                        .trim();

        String name =
                nameField
                        .getText()
                        .trim();

        String email =
                emailField
                        .getText()
                        .trim();

        String phone =
                phoneField
                        .getText()
                        .trim();

        String address =
                addressField
                        .getText()
                        .trim();

        String status =
                statusBox
                        .getSelectedItem()
                        .toString();

        if (!ValidationUtils
                .isNotEmpty(memberId)
                || !ValidationUtils
                .isNotEmpty(name)
                || !ValidationUtils
                .isValidEmail(email)
                || !ValidationUtils
                .isValidPhone(phone)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid member information."
            );

            return null;
        }

        return new Member(
                memberId,
                name,
                email,
                phone,
                address,
                status
        );
    }

    private void loadMembers() {

        displayMembers(
                memberDAO.getAllMembers()
        );
    }

    private void searchMembers() {

        displayMembers(
                memberDAO.searchMembers(
                        searchField
                                .getText()
                                .trim()
                )
        );
    }

    private void displayMembers(
            List<Member> members) {

        tableModel.setRowCount(0);

        for (Member member : members) {

            tableModel.addRow(
                    new Object[]{
                            member.getId(),
                            member.getMemberId(),
                            member.getName(),
                            member.getEmail(),
                            member.getPhone(),
                            member.getAddress(),
                            member.getStatus(),
                            member.getJoinDate()
                    }
            );
        }
    }

    private void loadSelectedMember() {

        int row =
                memberTable.getSelectedRow();

        if (row == -1) {
            return;
        }

        memberIdField.setText(
                tableModel
                        .getValueAt(row, 1)
                        .toString()
        );

        nameField.setText(
                tableModel
                        .getValueAt(row, 2)
                        .toString()
        );

        emailField.setText(
                tableModel
                        .getValueAt(row, 3)
                        .toString()
        );

        phoneField.setText(
                tableModel
                        .getValueAt(row, 4)
                        .toString()
        );

        addressField.setText(
                tableModel
                        .getValueAt(row, 5)
                        .toString()
        );

        statusBox.setSelectedItem(
                tableModel
                        .getValueAt(row, 6)
                        .toString()
        );
    }

    private void clearFields() {

        memberIdField.setText("");
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        addressField.setText("");

        statusBox.setSelectedIndex(0);

        memberTable.clearSelection();
    }
}