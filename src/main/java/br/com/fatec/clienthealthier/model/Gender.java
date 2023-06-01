package br.com.fatec.clienthealthier.model;

public enum Gender {

    M ("Male"),
    F ("Female"),
    NINF("Not informed");

    private String name;

    Gender(String name) {
        this.name = name;
    }

}
