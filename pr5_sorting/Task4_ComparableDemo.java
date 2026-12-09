package pr5_sorting;

public class Task4_ComparableDemo {

    public static void selectionSort(Comparable[] list) {
        for (int index = 0; index < list.length - 1; index++) {
            int min = index;
            for (int scan = index + 1; scan < list.length; scan++) {
                if (list[scan].compareTo(list[min]) < 0) {
                    min = scan;
                }
            }
            Comparable temp = list[min];
            list[min] = list[index];
            list[index] = temp;
        }
    }

    public static class Book implements Comparable<Book> {
        private String title;
        public Book(String title) { this.title = title; }
        public String getTitle() { return title; }

        @Override
        public int compareTo(Book other) {
            return this.title.compareTo(other.title);
        }

        @Override
        public String toString() { return "Book{" + title + '}';
        }
    }

    public static void main(String[] args) {
        Student[] students = {
            new Student("2024003", 72.5),
            new Student("2024001", 88.0),
            new Student("2024002", 91.5)
        };
        selectionSort(students);
        System.out.println("Студенты по iDNumber:");
        for (Student s : students) System.out.println("  " + s);

        Book[] books = {
            new Book("Java"),
            new Book("Algorithms"),
            new Book("C++")
        };
        selectionSort(books);
        System.out.println("\nКниги по названию:");
        for (Book b : books) System.out.println("  " + b);
    }
}
