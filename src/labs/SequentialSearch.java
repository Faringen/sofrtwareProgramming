package labs;
//В последовательности неотрицательных целых чисел не превышающих 10000, размером 1000 элементов найти число R удовлетворяющие следующим условиям:
//
//R максимально;
//
//R кратно 14;
//
//R произведение 2х различных элементов последовательности;
//
//если такого числа нет вывести -1

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SequentialSearch {
    static void main() {
        try {
            int RNumber = 0;
            int[] numsFromFile = new int[1000];

            Scanner inFile = new Scanner(new File("D:\\Code\\IDEA Project\\sofrtwareProgramming\\resource\\seacrch.txt"));

            for (int i = 0; i < numsFromFile.length; i++) {
                if(inFile.nextInt() > 10000) continue;
                else numsFromFile[i] = inFile.nextInt();
            }

            int result = -1;

            for (int i = 0; i < numsFromFile.length; i++) {
                for (int j = i++; j < numsFromFile.length; j++) {
                    int num = numsFromFile[i] * numsFromFile[j];
                    if(num % 14 == 0 && num > result){
                        result = num;
                    }
                }
            }
            System.out.println("Ответ: "+result);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }



}
