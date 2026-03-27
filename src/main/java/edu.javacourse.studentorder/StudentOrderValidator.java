package edu.javacourse.studentorder;

public class StudentOrderValidator {
  public static void main(String[] args) {
    checkAll();
  }

  static void checkAll() {
    checkCityRegister();
    checkIsWedding();
    checkHasChildren();
    checkIsStudent();
  }
  static void checkCityRegister() {
    System.out.println("checkCityRegister is running");
  }
  static void checkIsWedding() {
    System.out.println("checkIsWedding is running");
  }
  static void checkHasChildren() {
    System.out.println("checkHasChildren is running");
  }
  static void checkIsStudent() {
    System.out.println("checkIsStudent is running");
  }
}
