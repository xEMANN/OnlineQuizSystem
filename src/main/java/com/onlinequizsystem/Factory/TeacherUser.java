
package com.onlinequizsystem.Factory;

public class TeacherUser implements User {

    @Override
    public String getRole() {
        return "Teacher";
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
        return true;
    }

    @Override
    public boolean canCopyQuiz() {
        return true;
    }

    @Override
    public boolean canEditQuiz() {
        return true;
    }

    @Override
    public boolean canViewTeacherResults() {
        return true;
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
    return false;
}

@Override
public boolean canDeleteCourse() {
    return false;
}
}
