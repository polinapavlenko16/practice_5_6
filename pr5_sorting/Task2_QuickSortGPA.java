package pr5_sorting;

import java.util.Comparator;

public class Task2_QuickSortGPA {

    public static class SortingStudentsByGPA implements Comparator<Student> {
        @Override
        public int compare(Student a, Student b) {
            return Double.compare(b.getGPA(), a.getGPA());
        }
    }

    public static void quickSort(Student[] list, int low, int high,
                                 Comparator<Student> comp) {
        if (low < high) {
            int p = partition(list, low, high, comp);
            quickSort(list, low, p - 1, comp);
            quickSort(list, p + 1, high, comp);
        }
    }

    private static int partition(Student[] list, int low, int high,
                                 Comparator<Student> comp) {
        Student pivot = list[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (comp.compare(list[j], pivot) <= 0) {
                i++;
                Student temp = list[i];
                list[i] = list[j];
                list[j] = temp;
            }
        }
        Student temp = list[i + 1];
        list[i + 1] = list[high];
        list[high] = temp;
        return i + 1;
    }

    public static void main(String[] args) {
        Student[] students = {
            new Student("2024003", 72.5),
            new Student("2024001", 88.0),
            new Student("2024002", 91.5),
            new Student("2024005", 64.0),
            new Student("2024004", 79.0)
        };

        System.out.println("До сортировки по GPA:");
        for (Student s : students) System.out.println("  " + s);

        quickSort(students, 0, students.length - 1, new SortingStudentsByGPA());

        System.out.println("\nПосле быстрой сортировки по GPA (убывание):");
        for (Student s : students) System.out.println("  " + s);
    }
}
