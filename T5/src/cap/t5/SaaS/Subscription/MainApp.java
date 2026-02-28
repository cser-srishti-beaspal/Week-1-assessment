package cap.t5.SaaS.Subscription;

public class MainApp {

    public static void main(String[] args) {

        SaaSRevenue revenue = new SaaSRevenue();

        String tier = "PRO";
        String[] addons = {"STORAGE", "AI-MODULE"};
        boolean yearly = true;
        int referrals = 4;

        revenue.calculateRevenue(tier, addons, yearly, referrals);
    }
}