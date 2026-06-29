package domain.entities;

public class BasicPlan implements SubscriptionPlan {
    private static final int MAX_ACTIVE_ENROLLMENTS = 3;

    @Override
    public String getName() {
        return "BasicPlan";
    }

    @Override
    public boolean canEnroll(int activeEnrollments) {
        return activeEnrollments < MAX_ACTIVE_ENROLLMENTS;
    }

    @Override
    public String toString() {
        return getName();
    }
}
