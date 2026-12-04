package pl.misiekprogrammer.privatephoto.model;

public enum PrintAspectRatio {

    NONE("None", 0.0),
    RATIO_10X15("10x15 (2:3)", 2.0 / 3.0),
    RATIO_9X13("9x13 (3:4)", 3.0 / 4.0),
    RATIO_13X18("13x18 (5:7)", 5.0 / 7.0);

    private final String label;
    private final double ratio;

    PrintAspectRatio(String label, double ratio) {
        this.label = label;
        this.ratio = ratio;
    }

    public double getRatio() {
        return ratio;
    }

    @Override
    public String toString() {
        return label;
    }
}
