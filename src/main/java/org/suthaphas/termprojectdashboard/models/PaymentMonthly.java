package org.suthaphas.termprojectdashboard.models;

public class PaymentResponse {
    private String summaryId;
    private String period;
    private String periodType;
    private String totalRevenue;
    private String totalCommission;
    private String netRevenue;
    private String saleCount;
    private String updatedAt;
    PaymentMonthly(String summaryId, String period, String totalRevenue,  String totalCommission, String netRevenue, String saleCount, String updatedAt){
        this.summaryId = summaryId;
        this.period = period;
        this.totalRevenue = totalRevenue;
        this.totalCommission = totalCommission;
        this.netRevenue = netRevenue;
        this.saleCount = saleCount;
        this.updatedAt = updatedAt;
    }

    public void setSummaryId(String summaryId) {
        this.summaryId = summaryId;
    }

    public String getSummaryId(){ return this.summaryId;}

    public void setPeriod(String period) {
        this.period = period;
    }

    public String getPeriod() {
        return period;
    }

    public String getPeriodType() {
        return periodType;
    }

    public void setPeriodType(String periodType) {
        this.periodType = periodType;
    }

    public String getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(String totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public String getTotalCommission() {
        return totalCommission;
    }

    public void setTotalCommission(String totalCommission) {
        this.totalCommission = totalCommission;
    }

    public void setNetRevenue(String netRevenue) {
        this.netRevenue = netRevenue;
    }

    public String getNetRevenue() {
        return netRevenue;
    }

    public void setSaleCount(String saleCount) {
        this.saleCount = saleCount;
    }

    public String getSaleCount() {
        return saleCount;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public String toString() {
        return "PaymentMonthly[summaryId="+this.summaryId+",period="+this.period+",periodType="+this.periodType
                +",totalRevenue="+this.totalRevenue+",totalCommission="+this.totalCommission+",netRevenue="+this.netRevenue
                +",saleCount="+this.saleCount+",updatedAt="+this.updatedAt+"]";
    }
}