
package com.onlinequizsystem.Factory;

public class AdminUser implements User {

    @Override
    public String getRole() {
        return "Admin";
    }

    @Override
    public boolean canAddUser() {
        return true;
    }

    @Override
    public boolean canEditUser() {
        return true;
    }

    @Override
    public boolean canDeleteUser() {
        return true;
    }

    @Override
    public boolean canAddCourse() {
        return true;
    }

    @Override
    public boolean canEnrollStudent() {
        return true;
    }

    @Override
    public boolean canCreateQuiz() {
        return false;
    }

    @Override
    public boolean canCopyQuiz() {
        return false;
    }

    @Override
    public boolean canEditQuiz() {
        return false;
    }

    @Override
    public boolean canViewTeacherResults() {
        return false;
    }

    @Override
    public boolean canViewAvailableQuizzes() {
        return false;
    }

    @Override
    public boolean canTakeQuiz() {
        return false;
    }

    @Override
    public boolean canViewOwnResults() {
        return false;
    }
    
    @Override
    public boolean canEditCourse() {
      return true;
  }

    @Override
    public boolean canDeleteCourse() {
      return true;
   }
}
