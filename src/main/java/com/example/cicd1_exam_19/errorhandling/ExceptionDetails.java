package com.example.cicd1_exam_19.errorhandling;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

public class ExceptionDetails {
    public ExceptionDetails(String fieldName, String fieldMessage) {
        FieldName = fieldName;
        FieldMessage = fieldMessage;
    }

    public String getFieldName() {
        return FieldName;
    }

    public void setFieldName(String fieldName) {
        FieldName = fieldName;
    }

    public String getFieldMessage() {
        return FieldMessage;
    }

    public void setFieldMessage(String fieldMessage) {
        FieldMessage = fieldMessage;
    }

    String FieldName;
    String FieldMessage;


}
