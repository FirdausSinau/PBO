package com.codeway.daoTemplate.app;

import com.codeway.daoTemplate.sample.User;
import com.codeway.daoTemplate.sample.UserDaoImpl;
import com.codeway.daoTemplate.utils.TemplateLogger;

public class Main {

    private static final UserDaoImpl USER_DAO = new UserDaoImpl();

    public static void main(String[] args) {
        TemplateLogger.shouldLog = false;

        try {
            User user = createUser();
            show("=== CREATE ===", user);
            show("=== READ ===", USER_DAO.getUserByMobileNo(user.getMobile()));

            updateUser(user);
            show("=== AFTER UPDATE ===", USER_DAO.get(user.getId()));

            deleteUser(user.getId());
            show("=== AFTER DELETE ===", USER_DAO.get(user.getId()));
        } catch (Exception e) {
            System.err.println("Operasi gagal: " + e.getMessage());
        }
    }

    private static User createUser() throws Exception {
        User user = new User();
        user.setName("user 2 ");
        user.setEmail("test@abc1.com");
        user.setMobile("999999998");

        USER_DAO.save(user);
        return user;
    }

    private static void updateUser(User user) throws Exception {
        user.setName("user 2 updated");
        user.setEmail("updated@abc1.com");

        USER_DAO.update(user);
    }

    private static void deleteUser(Integer id) throws Exception {
        USER_DAO.remove(id);
    }

    private static void show(String label, User user) {
        System.out.println(label);

        if (user == null) {
            System.out.println("data: tidak ditemukan");
        } else {
            System.out.println("id    : " + user.getId());
            System.out.println("name  : " + user.getName());
            System.out.println("email : " + user.getEmail());
            System.out.println("mobile: " + user.getMobile());
        }

        System.out.println();
    }
}
