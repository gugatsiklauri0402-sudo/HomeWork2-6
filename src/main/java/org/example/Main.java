package org.example;

public class Main {

    public static void main(String[] args) {

        Main obj1 = new Main();

        int[] numbers = {10, 20, 30, 40, 50};
        String[] strings = {"Automation testing"};

        obj1.printArray(numbers);
        obj1.printArray(strings);
    }

    void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }


     void printArray(String[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}





