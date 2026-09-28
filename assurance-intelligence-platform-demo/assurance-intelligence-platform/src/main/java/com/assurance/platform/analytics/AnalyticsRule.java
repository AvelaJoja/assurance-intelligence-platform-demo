package com.assurance.platform.analytics;

import com.assurance.platform.risk.RiskAlert;
import com.assurance.platform.transaction.TransactionRecord;
import java.util.List;

public interface AnalyticsRule {
    String code();
    String name();
    List<RiskAlert> evaluate(List<TransactionRecord> transactions);
}
