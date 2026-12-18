
package com.onlinequizsystem.Factory;

public class StudentUser implements User {

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public boolean canAddUser() {
        return false;
    }

    @Override
    public boolean canEditUser() {
        return false;
    }

    @Override
    public boolean canDeleteUser() {
        return false;
    }

    @Override
    public boolean canAddCourse() {
        return false;
    }

    @Override
    public boolean canEnrollStudent() {
        return false;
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
        return true;
    }

    @Override
    public boolean canTakeQuiz() {
        return true;
    }

    @Override
    public boolean canViewOwnResults() {
        return true;
    }
    
    @Override
public boolean canEditCourse() {
    return false;
}

@Override
public boolean canDeleteCourse() {
    return false;
}
}
