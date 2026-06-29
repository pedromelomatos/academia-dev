package domain.entities;

public interface SubscriptionPlan {
    String getName();

    boolean canEnroll(int activeEnrollments);
}
