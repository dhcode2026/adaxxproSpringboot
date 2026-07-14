package com.adz.adzimpression.payload.dayofweek;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DayOfWeekBasedResponse {

    private String exchangeName;
    private String dayName;
    private Integer dayOrder;
    private Long totalImpressions;
    private Long totalClicks;
    private BigDecimal totalSpend;
    private Long totalConversion;
    private BigDecimal totalCtr;

    private List<DayOfWeekCampaignBasedResponse> dayOfWeekCampaignBasedResponseList;
    // Constructor used by native query / Hibernate. Use Object parameters so reflection
    // won't fail when JDBC returns types like BigDecimal, Long, Integer, etc.
    public DayOfWeekBasedResponse(Object exchangeName, Object dayName, Object dayOrder, Object totalImpressions, Object totalClicks, Object totalSpend, Object totalConversion, Object totalCtr) {
        this.exchangeName = toStringSafe(exchangeName);
        this.dayName = toStringSafe(dayName);
        this.dayOrder = toIntegerSafe(dayOrder);
        this.totalImpressions = toLongSafe(totalImpressions);
        this.totalClicks = toLongSafe(totalClicks);
        this.totalSpend = toBigDecimalSafe(totalSpend);
        this.totalConversion = toLongSafe(totalConversion);
        this.totalCtr = toBigDecimalSafe(totalCtr);
    }

    private String toStringSafe(Object o) {
        return o == null ? null : String.valueOf(o);
    }

    private Integer toIntegerSafe(Object o) {
        if (o == null) return null;
        if (o instanceof Integer) return (Integer) o;
        if (o instanceof Number) return ((Number) o).intValue();
        try { return Integer.parseInt(o.toString()); } catch (Exception e) { return null; }
    }

    private Long toLongSafe(Object o) {
        if (o == null) return null;
        if (o instanceof Long) return (Long) o;
        if (o instanceof Number) return ((Number) o).longValue();
        try { return Long.parseLong(o.toString()); } catch (Exception e) { return null; }
    }

    private BigDecimal toBigDecimalSafe(Object o) {
        if (o == null) return null;
        if (o instanceof BigDecimal) return (BigDecimal) o;
        if (o instanceof Number) return BigDecimal.valueOf(((Number) o).doubleValue());
        try { return new BigDecimal(o.toString()); } catch (Exception e) { return null; }
    }


}