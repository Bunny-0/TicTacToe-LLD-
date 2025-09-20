package com.example.systemDesign.LLD.Models;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Board {

    int dimensions;

    Cell cells[][];

    public Board(int dimensions){

        this .dimensions= dimensions;
        cells=new Cell[dimensions][dimensions];
         for(int i=0;i<dimensions;i++){
              for(int j=0;j<dimensions;j++){
                cells[i][j]=new Cell();
              }
         }
    }

    public void displayBoard(){
        for(int i=0;i<dimensions;i++){
            for(int j=0;j<dimensions;j++){
                if(cells[i][j].getSymbol()==null){
                    System.out.print("_ ");
                }else{
                    System.out.print(cells[i][j].getSymbol()+" ");
                }
            }
            System.out.println();
        }
    }
}
