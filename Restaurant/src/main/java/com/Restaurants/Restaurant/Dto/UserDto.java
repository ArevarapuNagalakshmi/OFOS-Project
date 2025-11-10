package com.Restaurants.Restaurant.Dto;

import java.util.Objects;

public class UserDto {
         private Long id;
        private String userName;
        private String password;
        private String email;
        private String userCode;

    public UserDto(Long id, String userName, String password, String email, String userCode) {
            this.id = id;
            this.userName = userName;
            this.password = password;
            this.email = email;
            this.userCode = userCode;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getUserName() {
            return userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getUserCode() {
            return userCode;
        }

        public void setUserCode(String userCode) {
            this.userCode = userCode;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            UserDto userDto = (UserDto) o;
            return Objects.equals(id, userDto.id) && Objects.equals(userName, userDto.userName) && Objects.equals(password, userDto.password) && Objects.equals(email, userDto.email) && Objects.equals(userCode, userDto.userCode);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, userName, password, email, userCode);
        }

        @Override
        public String toString() {
            return "UserDto{" +
                    "id=" + id +
                    ", userName='" + userName + '\'' +
                    ", password='" + password + '\'' +
                    ", email='" + email + '\'' +
                    ", userCode='" + userCode + '\'' +
                    '}';
        }
    }


