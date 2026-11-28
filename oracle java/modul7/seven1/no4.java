public class no4 {
    private String name;
    private int credits;
    private double gpa;
    private double qualityPoints;

    public no4(String name, int credits, double qualityPoints) {
        this.name = name;
        this.credits = credits;
        this.qualityPoints = qualityPoints;
        this.gpa = (credits > 0) ? (qualityPoints / credits) : 0.0;
    }

    // a. Mengembalikan nilai rata-rata IP saat ini (poin mutu dibagi kredit)
    public double getGPA() {
        if (credits == 0) {
            return 0.0;
        }
        return qualityPoints / credits;
    }

    // b. Menerima input kredit dan poin mutu, lalu memperbarui kredit, poin mutu, dan IP
    public void updateAcademicRecord(int additionalCredits, double additionalQualityPoints) {
        this.credits += additionalCredits;
        this.qualityPoints += additionalQualityPoints;
        this.gpa = getGPA();
    }

    public String getName() {
        return name;
    }

    public int getCredits() {
        return credits;
    }

    public double getQualityPoints() {
        return qualityPoints;
    }
}