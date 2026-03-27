package edu.javacourse.studentorder.validators;

import edu.javacourse.studentorder.domain.AnswerChildren;
import edu.javacourse.studentorder.domain.StudentOrder;

public class ChildrenValidator {

  AnswerChildren checkChildren(StudentOrder so) {
    System.out.println("Children Check is running");
    return  new AnswerChildren();
  }
}
