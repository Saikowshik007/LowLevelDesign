public enum Size {
    SMALL(1), MEDIUM(2), LARGE(3);
    private Integer size;
    Size(Integer size) {
        this.size = size;
    }
    public Integer getSize() {
        return size;
    }
}
