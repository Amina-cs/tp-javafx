package com.example.tp1.model.entities;

import com.example.tp1.model.entities.student;

// Helper class for the TableView to combine Student and Formation Average
public class StudentDisplay extends student {
    private double formationAverage;

    public StudentDisplay(student s, double formationAverage) {
        super(s.getId(), s.getName(), s.getMoyenne(), s.getFormationId());
        this.formationAverage = formationAverage;
    }

    // Getter required by the TableView (Property is 'formationAvgCol' mapped to 'formationAverage')
    public double getFormationAverage() {
        return formationAverage;
    }
}