package com.dth.stms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


    public class StudentsDTO {


        private Long id;

        @NotBlank(message = "first name is required")
        private String firstName;

        @NotBlank(message = "last name is required")
        private String lastName;

        @NotBlank(message = "email is required")
        private String email;

        private String phoneNumber;

        @Size(max = 500, message = "Address must be within 500 characters")
        private String address;


        private boolean active;


        public boolean isActive() {
            return this.active;
        }

        public void setActive(final boolean active) {
            this.active = active;
        }

        public String getPhoneNumber() {
            return this.phoneNumber;
        }

        public void setPhoneNumber(final String phoneNumber) {
            this.phoneNumber = phoneNumber;
        }

        public String getAddress() {
            return this.address;
        }

        public void setAddress(final String address) {
            this.address = address;
        }

        public String getEmail() {
            return this.email;
        }

        public void setEmail(final String email) {
            this.email = email;
        }

        public String getFirstName() {
            return this.firstName;
        }

        public void setFirstName(final String firstName) {
            this.firstName = firstName;
        }

        public String getLastName() {
            return this.lastName;
        }

        public void setLastName(final String lastName) {
            this.lastName = lastName;
        }

        public Long getId() {
            return this.id;
        }

        public void setId(final Long id) {
            this.id = id;
        }


}
