package org.sky.container.common;

public class jav {

        public static void main(String[] args) {
            StringBuilder sb = new StringBuilder();
            sb.append("INSERT INTO user (no, name, password, sex, roleId, phone, isvalid) VALUES \n");

            for (int i = 1; i <= 50; i++) {
                String no = "user" + i;
                String name = "Name" + i;
                String password = "password" + i;
                int sex = i % 2; // Alternate between 0 and 1
                int roleId = i % 3; // Alternate between 0, 1, and 2
                String phone = "123456789" + String.format("%02d", i);
                String isvalid = "true";

                sb.append(String.format("('%s', '%s', '%s', %d, %d, '%s', '%s')",
                        no, name, password, sex, roleId, phone, isvalid));

                if (i < 50) {
                    sb.append(",\n");
                } else {
                    sb.append(";\n");
                }
            }

            System.out.println(sb.toString());
        }
    }



