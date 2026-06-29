public class Hideout<T> {
    private T hidding;

    public Hideout() {
    }

    public void putIntoHideout(T toHide) {
        this.hidding = toHide;
    }

    public T takeFromHideout() {
        T value = this.hidding;
        this.hidding = null;
        return value;

    }

    public boolean isInHideout() {
        return this.hidding != null;
    }
}
