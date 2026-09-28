package com.assurance.platform.analytics;

import com.assurance.platform.audit.AuditService;
import com.assurance.platform.organization.Organization;
import com.assurance.platform.risk.*;
import com.assurance.platform.transaction.TransactionRecord;
import com.assurance.platform.transaction.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {
    private final TransactionRepository transactions;
    private final RiskAlertRepository alerts;
    private final AuditService auditService;

    public AnalyticsService(TransactionRepository transactions, RiskAlertRepository alerts,
                            AuditService auditService) {
        this.transactions = transactions;
        this.alerts = alerts;
        this.auditService = auditService;
    }

    @Transactional
    public int runAll(Organization org, UUID userId, String role) {
        List<TransactionRecord> tx = transactions.findAllByOrganizationId(org.getId());
        List<RiskAlert> generated = new ArrayList<>();

        generated.addAll(duplicateInvoices(org, tx));
        generated.addAll(splitTransactions(org, tx));
        generated.addAll(unusualValues(org, tx));
        generated.addAll(weekendPayments(org, tx));

        alerts.saveAll(generated);
        auditService.record("ANALYTICS_RUN", userId, org.getId(), role,
                "ANALYTICS_RUN", null, "RUN_ALL", "alertsGenerated=" + generated.size());
        return generated.size();
    }

    private RiskAlert base(Organization org, RiskCategory cat, RiskSeverity sev,
                           String code, String title, String explanation, double score) {
        RiskAlert a = new RiskAlert();
        a.setOrganization(org);
        a.setCategory(cat);
        a.setSeverity(sev);
        a.setRuleCode(code);
        a.setTitle(title);
        a.setExplanation(explanation);
        a.setRiskScore(BigDecimal.valueOf(score));
        return a;
    }

    private List<RiskAlert> duplicateInvoices(Organization org, List<TransactionRecord> tx) {
        return tx.stream()
            .collect(Collectors.groupingBy(t -> t.getSupplierCode()+"|"+t.getInvoiceNumber()))
            .values().stream()
            .filter(g -> g.size() > 1)
            .map(g -> base(org, RiskCategory.DUPLICATE_PAYMENT, RiskSeverity.CRITICAL,
                "DUPLICATE-INVOICE",
                "Potential duplicate invoice",
                "The same supplier and invoice number occur " + g.size() +
                    " times. Review source documents, payment status and supporting evidence.",
                0.97))
            .toList();
    }

    private List<RiskAlert> splitTransactions(Organization org, List<TransactionRecord> tx) {
        Map<String, List<TransactionRecord>> groups = tx.stream()
            .collect(Collectors.groupingBy(t -> t.getSupplierCode()+"|"+t.getTransactionDate()));
        return groups.values().stream()
            .filter(g -> g.size() >= 3 && g.stream()
                .map(TransactionRecord::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .compareTo(BigDecimal.valueOf(90000)) > 0)
            .map(g -> base(org, RiskCategory.SPLIT_TRANSACTION, RiskSeverity.HIGH,
                "SPLIT-TRANSACTION",
                "Potential split transaction pattern",
                "Multiple transactions for the same supplier on the same date exceed the configured aggregation threshold.",
                0.91))
            .toList();
    }

    private List<RiskAlert> unusualValues(Organization org, List<TransactionRecord> tx) {
        Map<String, Double> avg = tx.stream().collect(Collectors.groupingBy(
            TransactionRecord::getSupplierCode,
            Collectors.averagingDouble(t -> t.getAmount().doubleValue())
        ));
        return tx.stream()
            .filter(t -> t.getAmount().doubleValue() > avg.getOrDefault(t.getSupplierCode(), 0d) * 3
                      && t.getAmount().doubleValue() > 50000)
            .map(t -> base(org, RiskCategory.UNUSUAL_VALUE, RiskSeverity.HIGH,
                "UNUSUAL-VALUE",
                "Transaction materially above supplier baseline",
                "Transaction " + t.getTransactionNumber() + " is materially above the historical supplier average. "
                    + "Review procurement context, approval chain and supporting documentation.",
                0.86))
            .toList();
    }

    private List<RiskAlert> weekendPayments(Organization org, List<TransactionRecord> tx) {
        return tx.stream()
            .filter(t -> {
                DayOfWeek d = t.getTransactionDate().getDayOfWeek();
                return d == DayOfWeek.SATURDAY || d == DayOfWeek.SUNDAY;
            })
            .map(t -> base(org, RiskCategory.WEEKEND_PAYMENT, RiskSeverity.MEDIUM,
                "WEEKEND-PAYMENT",
                "Weekend transaction",
                "Transaction occurred outside the normal Monday-to-Friday processing window. "
                    + "Confirm whether the transaction was authorised and operationally justified.",
                0.64))
            .toList();
    }
}
