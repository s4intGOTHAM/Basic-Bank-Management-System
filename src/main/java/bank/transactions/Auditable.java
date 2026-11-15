package bank.transactions;

@FunctionalInterface
public interface Auditable {
    public String generateAuditTrail();


}
