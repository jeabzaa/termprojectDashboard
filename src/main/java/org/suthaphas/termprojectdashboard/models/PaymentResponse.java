package org.suthaphas.termprojectdashboard.models;

import java.util.List;


public class PaymentResponse {
    private String code;
    private String message;
    private List<PaymentMonthly> data;
    PaymentResponse(String code, String message, List<PaymentMonthly> data){
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public List<PaymentMonthly> getData() {
        return data;
    }

    public void setData(List<PaymentMonthly> data) {
        this.data = data;
    }

    @Override
    public String toString(){
        return "PaymentResponse[code="+this.code+",message="+this.message+",data="+this.data.toString()+"]";
    }
}
