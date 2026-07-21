package com.wis.product_service.dto.response;

import java.math.BigDecimal;

public interface DashboardResponse {

    String getCategory();

    Long getTotalProduct();

    Long getTotalStock();

    BigDecimal getInventoryValue();

}
