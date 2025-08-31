	package com.store.Store.controller.errors;
	
	
	
	import java.time.LocalDateTime;
	
	import org.springframework.http.HttpStatus;
	
	import com.fasterxml.jackson.annotation.JsonFormat;
	
	public class ErrorResponse {
		
		private HttpStatus status;
		@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyyMMdd hh:mm:ss")
		private LocalDateTime timeStamp;
		private String message;
		
		public ErrorResponse(HttpStatus status) {
			this.status = status;
		}
		
		
		public ErrorResponse(HttpStatus status, String message) {
			this();
			this.status = status;
			this.message = message;
		}
		
		public ErrorResponse() {
			timeStamp = LocalDateTime.now();
		}
		
		public HttpStatus getStatus() {
			return status;
		}
		
		
		
		public String getMessage() {
	        return message;
	    }
	
		public void setMessage(String message) {
	        this.message = message;
	    }
	}
