public class Taxpayer {


        private String socialSecurityNumber;
        private double yearlyGrossIncome;
        private double tax;

        public Taxpayer() {}

        public String getSocialSecurityNumber() {
            return socialSecurityNumber;
        }

        public void setSocialSecurityNumber(String socialSecurityNumber) {
            this.socialSecurityNumber = socialSecurityNumber;
        }

        public double getYearlyGrossIncome() {
            return yearlyGrossIncome;
        }

        public void setYearlyGrossIncome(double yearlyGrossIncome) {
            this.yearlyGrossIncome = yearlyGrossIncome;
            calculateTax();
        }

        public double getTax() {
            return tax;
        }

        private void calculateTax() {
            if (yearlyGrossIncome < 30000) {
                tax = yearlyGrossIncome * 0.15;
            } else {
                tax = yearlyGrossIncome * 0.28;
            }
        }

        public String toString() {
            return String.format("Social Security Number: %s\nYearly Gross Income: %.2f\nTax Owed: %.2f",
                    socialSecurityNumber, yearlyGrossIncome, tax);
        }
    }


