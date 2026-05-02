package org.suthaphas.termprojectdashboard.models;

import org.springframework.stereotype.Component;

@Component
public class PaymentDTO {
    private boolean success;
    private Object data;
    public PaymentDTO(){

    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public Object getData() {
        return data;
    }

    @Override
    public String toString(){
        return "PaymentDOT[success="+this.success+",data="+this.data.toString()+"]";
    }
}
