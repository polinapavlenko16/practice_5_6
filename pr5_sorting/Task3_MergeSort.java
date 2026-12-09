package pr5_sorting;

public class Task3_MergeSort {

    public static void mergeSort(Comparable[] list, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(list, left, mid);
            mergeSort(list, mid + 1, right);
            merge(list, left, mid, right);
        }
    }

    private static void merge(Comparable[] list, int left, int mid, int right) {
        Comparable[] temp = new Comparable[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            if (list[i].compareTo(list[j]) <= 0) temp[k++] = list[i++];
            else                                  temp[k++] = list[j++];
        }
        while (i <= mid)  temp[k++] = list[i++];
        while (j <= right) temp[k++] = list[j++];
        System.arraycopy(temp, 0, list, left, temp.length);
    }

    public static Student[] mergeTwoLists(Student[] first, Student[] second) {
        Student[] combined = new Student[first.length + second.length];
        System.arraycopy(first, 0, combined, 0, first.length);
        System.arraycopy(second, 0, combined, first.length, second.length);
        mergeSort(combined, 0, combined.length - 1);
        return combined;
    }

    public static void main(String[] args) {
        Student[] groupA = {
            new Student("2024003", 72.5),
            new Student("2024001", 88.0)
        };
        Student[] groupB = {
            new Student("2024006", 95.0),
            new Student("2024002", 91.5),
            new Student("2024004", 79.0)
        };

        Student[] merged = mergeTwoLists(groupA, groupB);

        System.out.println("Объединённый отсортированный список (по iDNumber):");
        for (Student s : merged) System.out.println("  " + s);
    }
}
