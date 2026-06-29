package domain.entities;

import domain.exceptions.BusinessException;

public class Student extends User {
    private SubscriptionPlan subscriptionPlan;

    public Student(String name, String email, SubscriptionPlan subscriptionPlan) {
        super(name, email);
        setSubscriptionPlan(subscriptionPlan);
    }

    public SubscriptionPlan getSubscriptionPlan() {
        return subscriptionPlan;
    }

    public void setSubscriptionPlan(SubscriptionPlan subscriptionPlan) {
        if (subscriptionPlan == null) {
            throw new BusinessException("Subscription plan is required.");
        }
        this.subscriptionPlan = subscriptionPlan;
    }

    public boolean canEnroll(int activeEnrollments) {
        return subscriptionPlan.canEnroll(activeEnrollments);
    }

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public String toString() {
        return getName() + " <" + getEmail() + "> - " + subscriptionPlan.getName();
    }
}
