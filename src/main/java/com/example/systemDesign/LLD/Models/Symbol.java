package com.example.systemDesign.LLD.Models;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Symbol {

    Character ch;

    public Symbol(Character ch) {
        this.ch = ch;
    }
}
