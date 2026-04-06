import java.util.ArrayList;

public class Sorting {
    static LinkedListStack mergeSortByTitleF(LinkedListStack linkedListStack) {
        if (linkedListStack.isEmpty()) {
            return linkedListStack;
        }
        Book[] books = new Book[linkedListStack.size()];
        for (int i = 0; i < books.length; i++) {
            books[i] = linkedListStack.pop();
        }
        books = mergeSort(books);
        for (int i = books.length - 1; i >= 0; i--) {
            linkedListStack.push(books[i]);
        }

        return linkedListStack;
    }

    public static Book[] mergeSort(Book[] books) {
        if (books.length < 2) {
            return books;
        }
        int mid = books.length / 2;
        Book[] left = new Book[mid];
        Book[] right = new Book[books.length - mid];
        System.arraycopy(books, 0, left, 0, mid);
        System.arraycopy(books, mid, right, 0, books.length - mid);
        left = mergeSort(left);
        right = mergeSort(right);
        return mergeSortByTitleS(left, right);
    }

    private static Book[] mergeSortByTitleS(Book[] left, Book[] right) {
        Book[] sortedBooks = new Book[left.length + right.length];
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i].getTitle().compareToIgnoreCase(right[j].getTitle()) <= 0) {
                sortedBooks[k++] = left[i++];
            } else {
                sortedBooks[k++] = right[j++];
            }
        }
        while (i < left.length) {
            sortedBooks[k++] = left[i++];
        }
        while (j < right.length) {
            sortedBooks[k++] = right[j++];
        }
        return sortedBooks;
    }

    public static void mergeSort(ArrayList<Member> members) {
        if (members.size() < 2) {
            return;
        }
        int mid = members.size() / 2;
        ArrayList<Member> left = new ArrayList<>(members.subList(0, mid));
        ArrayList<Member> right = new ArrayList<>(members.subList(mid, members.size()));
        mergeSort(left);
        mergeSort(right);
        merge(members, left, right);
    }

    private static void merge(ArrayList<Member> members, ArrayList<Member> left, ArrayList<Member> right) {
        int i = 0, j = 0, k = 0;
        while (i < left.size() && j < right.size()) {
            if (left.get(i).getName().compareToIgnoreCase(right.get(j).getName()) <= 0) {
                members.set(k++, left.get(i++));
            } else {
                members.set(k++, right.get(j++));
            }
        }
        while (i < left.size()) {
            members.set(k++, left.get(i++));
        }
        while (j < right.size()) {
            members.set(k++, right.get(j++));
        }
    }

}
