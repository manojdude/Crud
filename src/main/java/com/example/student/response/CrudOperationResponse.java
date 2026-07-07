package com.example.student.response;

import java.util.List;

import lombok.Data;
@Data
public class CrudOperationResponse extends OperationResponse{
	   private BaseModel model;
	    private List<? extends BaseModel> childs;
}
