package com.adz.adzimpression.payload.spendrevenue;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OverviewResponse {
    private Overview overview = new Overview();

    @Data
    @NoArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Overview {
        private List<Exchange> exchanges = new ArrayList<>();
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Exchange {
        private String exchange;
        private Summary summary = new Summary();
        private List<Country> countries = new ArrayList<>();

        @JsonIgnore
        public void accumulate(Summary other) {
            this.summary.add(other);
        }
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Country {
        private String country;
        private Summary summary = new Summary();
        private List<Campaign> campaigns = new ArrayList<>();

        @JsonIgnore
        public void accumulate(Summary other) {
            this.summary.add(other);
        }
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Campaign {
        private Long campaignid;
        private String campaignname;
        private Summary summary = new Summary();
        private List<AdType> adtypes = new ArrayList<>();

        @JsonIgnore
        public void accumulate(Summary other) {
            this.summary.add(other);
        }
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class AdType {
        private String type;
        private Summary summary = new Summary();
        private List<Ad> ads = new ArrayList<>();

        @JsonIgnore
        public void accumulate(Summary other) {
            this.summary.add(other);
        }
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Ad {
        private Long adid;
        private String adname;
        private Metrics metrics = new Metrics();
    }

    @Data
    @NoArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Summary {
        private BigDecimal spend = BigDecimal.ZERO;
        private BigDecimal revenue = BigDecimal.ZERO;
        private BigDecimal cost_per_conversion;
        private BigDecimal revenue_per_conversion;

        @JsonIgnore
        private BigDecimal totalConversions = BigDecimal.ZERO;

        public void add(Summary other) {
            if (other == null) return;
            this.spend = this.spend.add(nullToZero(other.spend));
            this.revenue = this.revenue.add(nullToZero(other.revenue));
            this.totalConversions = this.totalConversions.add(nullToZero(other.totalConversions));
        }

        public void addValues(BigDecimal spend, BigDecimal revenue, BigDecimal conversions) {
            this.spend = this.spend.add(nullToZero(spend));
            this.revenue = this.revenue.add(nullToZero(revenue));
            this.totalConversions = this.totalConversions.add(nullToZero(conversions));
        }

        public void finalizeMetrics() {
            if (this.totalConversions != null && this.totalConversions.compareTo(BigDecimal.ZERO) > 0) {
                this.cost_per_conversion = this.spend.divide(this.totalConversions, 4, RoundingMode.HALF_UP);
                this.revenue_per_conversion = this.revenue.divide(this.totalConversions, 4, RoundingMode.HALF_UP);
            } else {
                this.cost_per_conversion = null;
                this.revenue_per_conversion = null;
            }
        }

        private BigDecimal nullToZero(BigDecimal bd) {
            return bd == null ? BigDecimal.ZERO : bd;
        }
    }

    @Data
    @NoArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Metrics {
        private BigDecimal spend = BigDecimal.ZERO;
        private BigDecimal revenue = BigDecimal.ZERO;
        private BigDecimal cost_per_conversion;
        private BigDecimal revenue_per_conversion;
    }
}

