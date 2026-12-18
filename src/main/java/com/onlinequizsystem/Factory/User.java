
package com.onlinequizsystem.Factory;

public interface User {

    String getRole();

    boolean canAddUser();

    boolean canEditUser();

    boolean canDeleteUser();

    boolean canAddCourse();

    boolean canEnrollStudent();

    boolean canCreateQuiz();

    boolean canCopyQuiz();

    boolean canEditQuiz();

    boolean canViewTeacherResults();

    boolean canViewAvailableQuizzes();

    boolean canTakeQuiz();

    boolean canViewOwnResults();
    
    boolean canEditCourse();

    boolean canDeleteCourse();
}
