package com.example.student.response;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;


@Data
public class OperationResponse {
	  private ResponseStatusEnum  operationStatus;
	  private String  operationMessage;
	  private List<String> errorMessages = new ArrayList<>();
}
