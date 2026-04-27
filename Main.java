public class Main {
    public static void main(String[] args) {
        Experiment exp = new Experiment();
        Sorter sorter = new Sorter();
        int[] sizes = {10, 100, 1000};

        System.out.println("Size\tBasic(ns)\tAdvanced(ns)");
        for (int size : sizes) {
            int[] arr = sorter.generateRandomArray(size);
            long timeBasic = exp.measureSortTime(arr, "basic");
            long timeAdv = exp.measureSortTime(arr, "advanced");
            System.out.println(size + "\t" + timeBasic + "\t\t" + timeAdv);
        }
    }
}