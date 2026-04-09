package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(){
        String name = "Java Program";
        int repeatCount = 5;
        for(int i = name.length()-1;i>=0;i--){
            System.out.println(name.charAt(i));
        }
    }
}
