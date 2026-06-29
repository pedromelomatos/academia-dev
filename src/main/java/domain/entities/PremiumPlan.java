package domain.entities;

public class PremiumPlan implements SubscriptionPlan {
    @Override
    public String getName() {
        return "PremiumPlan";
    }

    @Override
    public boolean canEnroll(int activeEnrollments) {
        return true;
    }

    @Override
    public String toString() {
        return getName();
    }
}
