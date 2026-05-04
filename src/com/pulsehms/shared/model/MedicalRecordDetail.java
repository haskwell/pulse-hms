package com.pulsehms.shared.model;

public class MedicalRecordDetail {

    public enum RecordType {
        Consultation, Lab, Radiology, Discharge, Other
    }

    private int recordDetailId;
    private RecordType type;
    private int recordId;
    private String content;

    public MedicalRecordDetail() {}

    public MedicalRecordDetail(RecordType type, int recordId, String content) {
        this.type = type;
        this.recordId = recordId;
        this.content = content;
    }

    public int getRecordDetailId()  { return recordDetailId; }
    public RecordType getType()     { return type; }
    public int getRecordId()        { return recordId; }
    public String getContent()      { return content; }

    public void setRecordDetailId(int recordDetailId)   { this.recordDetailId = recordDetailId; }
    public void setType(RecordType type)                { this.type = type; }
    public void setRecordId(int recordId)               { this.recordId = recordId; }
    public void setContent(String content)              { this.content = content; }

    @Override
    public String toString() {
        return "MedicalRecordDetail{recordDetailId=" + recordDetailId +
                ", type=" + type + ", recordId=" + recordId + ", content='" + content + "'}";
    }
}