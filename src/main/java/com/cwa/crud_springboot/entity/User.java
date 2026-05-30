package com.cwa.crud_springboot.entity;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "user")
@Data

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    private String role; // le role : c'est pour dire c'est un utilisateur basique ou un moderateur ou un admni

}
