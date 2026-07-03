package com.library.dao;

import com.library.model.Member;
import com.library.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {

    private final Connection connection;

    public MemberDAO() {
        connection = DatabaseConnection
                .getInstance()
                .getConnection();
    }

    public boolean addMember(Member member) {

        String sql = """
                INSERT INTO members
                (member_id, name, email, phone, address, status, join_date)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(
                    1,
                    member.getMemberId()
            );

            statement.setString(
                    2,
                    member.getName()
            );

            statement.setString(
                    3,
                    member.getEmail()
            );

            statement.setString(
                    4,
                    member.getPhone()
            );

            statement.setString(
                    5,
                    member.getAddress()
            );

            statement.setString(
                    6,
                    member.getStatus()
            );

            statement.setDate(
                    7,
                    Date.valueOf(member.getJoinDate())
            );

            return statement.executeUpdate() > 0;

        } catch (SQLException exception) {

            System.out.println(
                    "Add member error: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public List<Member> getAllMembers() {

        List<Member> members =
                new ArrayList<>();

        String sql =
                "SELECT * FROM members ORDER BY name";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                members.add(
                        createMember(resultSet)
                );
            }

        } catch (SQLException exception) {

            System.out.println(
                    "Load members error: "
                            + exception.getMessage()
            );
        }

        return members;
    }

    public List<Member> searchMembers(
            String keyword) {

        List<Member> members =
                new ArrayList<>();

        String sql = """
                SELECT *
                FROM members
                WHERE member_id LIKE ?
                OR name LIKE ?
                OR email LIKE ?
                OR phone LIKE ?
                ORDER BY name
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            String search =
                    "%" + keyword + "%";

            statement.setString(1, search);
            statement.setString(2, search);
            statement.setString(3, search);
            statement.setString(4, search);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {

                    members.add(
                            createMember(resultSet)
                    );
                }
            }

        } catch (SQLException exception) {

            System.out.println(
                    "Search member error: "
                            + exception.getMessage()
            );
        }

        return members;
    }

    public Member getMemberById(int id) {

        String sql = """
                SELECT *
                FROM members
                WHERE id = ?
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {

                    return createMember(
                            resultSet
                    );
                }
            }

        } catch (SQLException exception) {

            System.out.println(
                    "Find member error: "
                            + exception.getMessage()
            );
        }

        return null;
    }

    public boolean updateMember(
            Member member) {

        String sql = """
                UPDATE members
                SET member_id = ?,
                    name = ?,
                    email = ?,
                    phone = ?,
                    address = ?,
                    status = ?
                WHERE id = ?
                """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(
                    1,
                    member.getMemberId()
            );

            statement.setString(
                    2,
                    member.getName()
            );

            statement.setString(
                    3,
                    member.getEmail()
            );

            statement.setString(
                    4,
                    member.getPhone()
            );

            statement.setString(
                    5,
                    member.getAddress()
            );

            statement.setString(
                    6,
                    member.getStatus()
            );

            statement.setInt(
                    7,
                    member.getId()
            );

            return statement.executeUpdate() > 0;

        } catch (SQLException exception) {

            System.out.println(
                    "Update member error: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    public boolean deleteMember(int id) {

        String sql =
                "DELETE FROM members WHERE id = ?";

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;

        } catch (SQLException exception) {

            System.out.println(
                    "Delete member error: "
                            + exception.getMessage()
            );

            return false;
        }
    }

    private Member createMember(
            ResultSet resultSet)
            throws SQLException {

        return new Member(
                resultSet.getInt("id"),
                resultSet.getString("member_id"),
                resultSet.getString("name"),
                resultSet.getString("email"),
                resultSet.getString("phone"),
                resultSet.getString("address"),
                resultSet.getString("status"),
                resultSet
                        .getDate("join_date")
                        .toLocalDate()
        );
    }
}