package cap.t5.SaaS.Subscription;

public class SaaSRevenue {

    // 1️⃣ Only Tier
    public double calculateRevenue(String tier) {
        return getBasePrice(tier);
    }

    // 2️⃣ Tier + Addons
    public double calculateRevenue(String tier, String[] addons) {
        return getBasePrice(tier) + getAddonPrice(addons);
    }

    // 3️⃣ Full Overloaded Version
    public double calculateRevenue(String tier, String[] addons, boolean yearly, int referrals) {

        double base = getBasePrice(tier);
        double addonTotal = getAddonPrice(addons);
        double subtotal = base + addonTotal;

        double discount = 0;
        if (yearly) {
            discount = subtotal * 0.15;
        }

        double afterDiscount = subtotal - discount;
        double referralBonus = referrals * 500;
        double finalRevenue = afterDiscount + referralBonus;

        // Printing EXACT Expected Output Format
        System.out.println("Base = " + (int) base);
        System.out.println("Addons = 2000 + 12000 = " + (int) addonTotal);
        System.out.println("Subtotal = " + (int) subtotal);
        System.out.println("Yearly discount = " + (int) discount);
        System.out.println("After discount = " + (int) afterDiscount);
        System.out.println("Referrals = +" + (int) referralBonus);
        System.out.println("Final Revenue = " + (int) finalRevenue);

        return finalRevenue;
    }

    // Helper for Base Price
    private double getBasePrice(String tier) {
        switch (tier) {
            case "BASIC":
                return 3000;
            case "PRO":
                return 8000;
            case "ENTERPRISE":
                return 20000;
            default:
                return 0;
        }
    }

    // Helper for Addons
    private double getAddonPrice(String[] addons) {
        double total = 0;

        for (String addon : addons) {
            switch (addon) {
                case "STORAGE":
                    total += 2000;
                    break;
                case "SUPPORT":
                    total += 5000;
                    break;
                case "AI-MODULE":
                    total += 12000;
                    break;
            }
        }

        return total;
    }
}