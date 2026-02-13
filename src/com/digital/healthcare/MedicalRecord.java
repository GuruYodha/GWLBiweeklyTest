package com.digital.healthcare;

import java.time.LocalDate;

public class MedicalRecord {

    private String recordId;
    private LocalDate recordDate;

    public MedicalRecord(String recordId , LocalDate recordDate) {
        this.recordId = recordId;
        this.recordDate = recordDate;
    }

    public String getRecordId() { return recordId; }



    public LocalDate getRecordDate() { return recordDate; }

    public String getMedicalHistory() {
        return "Record ID: " + recordId +
                ", Date: " + recordDate;
    }
}
