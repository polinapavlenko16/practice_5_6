package pr5_sorting;

public class Task1_InsertionSort {

    public static void insertionSort(Comparable[] list) {
        for (int i = 1; i < list.length; i++) {
            Comparable key = list[i];
            int j = i - 1;
            while (j >= 0 && list[j].compareTo(key) > 0) {
                list[j + 1] = list[j];
                j--;
            }
            list[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        Student[] students = {
            new Student("2024003", 72.5),
            new Student("2024001", 88.0),
            new Student("2024002", 91.5),
            new Student("2024005", 64.0),
            new Student("2024004", 79.0)
        };

        System.out.println("До сортировки:");
        for (Student s : students) System.out.println("  " + s);

        insertionSort(students);

        System.out.println("\nПосле сортировки вставками по iDNumber:");
        for (Student s : students) System.out.println("  " + s);
    }
}
