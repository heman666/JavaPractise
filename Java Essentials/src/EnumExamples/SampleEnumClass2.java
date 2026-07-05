package EnumExamples;

public enum SampleEnumClass2 {
    MONDAY(101, "1st day of the week"),
    TUESDAY(102, "2nd day of the week"),
    WEDNESDAY(103, "3rd day of the week"),
    THURSDAY(104, "4th day of the week");

    private int val;
    private String comment;

    SampleEnumClass2(int val, String comment){
        this.val = val;
        this.comment = comment;
    }

    public int getVal(){
        return val;
    }
}
