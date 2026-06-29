import java.util.ArrayList;

public class ChangeHistory {
    private ArrayList<Double> historyOfAnItem;

    public ChangeHistory() {
        this.historyOfAnItem = new ArrayList<>();
    }

    public void add(double status) {
        this.historyOfAnItem.add(status);
    }

    public void clear() {
        this.historyOfAnItem.clear();
    }

    public double maxValue() {

        if (historyOfAnItem.isEmpty()) {
            return 0.0;
        }

        double maxValue = this.historyOfAnItem.get(0);
        for (Double changeOfQuantity : historyOfAnItem) {
            if (maxValue < changeOfQuantity) {
                maxValue = changeOfQuantity;
            }
        }
        return maxValue;
    }

    public double minValue() {

        if (historyOfAnItem.isEmpty()) {
            return 0.0;
        }

        double minValue = this.historyOfAnItem.get(0);
        for (Double changeOfQuantity : historyOfAnItem) {
            if (minValue > changeOfQuantity) {
                minValue = changeOfQuantity;
            }
        }
        return minValue;
    }

    public double average() {
        if (this.historyOfAnItem.isEmpty()) {
            return 0.0;
        }
        double sum = 0;

        for (Double changeOfQuantity : historyOfAnItem) {
            sum += changeOfQuantity;
        }

        return 1.0 * sum / this.historyOfAnItem.size();

    }

    @Override
    public String toString() {
        return this.historyOfAnItem.toString();
    }
}
