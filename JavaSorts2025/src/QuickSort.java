import java.util.*;

public class QuickSort<T> extends ObservableSort<T> {

    public T[] sort(T[] array, Comparator<T> comparator) {
        quicksort(array, 0, array.length - 1, comparator);
        notificarConclusao();
        return array;
    }

    public T[] sort(T[] array) {
        return sort(array, (a, b) -> ((Comparable<T>) a).compareTo(b));
    }

    private void quicksort(T[] array, int lowIndex, int highIndex, Comparator<T> comparator) {
        if (lowIndex >= highIndex) return;

        int pivotIndex = new Random().nextInt(highIndex - lowIndex + 1) + lowIndex;
        T pivot = array[pivotIndex];
        troca(array, pivotIndex, highIndex); 

        int leftPointer = partition(array, lowIndex, highIndex, pivot, comparator);

        quicksort(array, lowIndex, leftPointer - 1, comparator);
        quicksort(array, leftPointer + 1, highIndex, comparator);
    }

    private int partition(T[] array, int lowIndex, int highIndex, T pivot, Comparator<T> comparator) {
        int leftPointer = lowIndex;
        int rightPointer = highIndex - 1; 

        while (leftPointer <= rightPointer) {
            while (leftPointer <= rightPointer &&
                   comparator.compare(array[leftPointer], pivot) <= 0) {
                notificarComparacao(leftPointer, highIndex);
                leftPointer++;
            }
            while (leftPointer <= rightPointer &&
                   comparator.compare(array[rightPointer], pivot) >= 0) {
                notificarComparacao(rightPointer, highIndex);
                rightPointer--;
            }
            if (leftPointer < rightPointer) {
                troca(array, leftPointer, rightPointer);
            }
        }

        troca(array, leftPointer, highIndex); 
        return leftPointer;
    }

    private void troca(T[] array, int i, int j) {
        if (i != j) {
            T temp = array[i];
            array[i] = array[j];
            array[j] = temp;
            notificarTroca(i, j);
        }
    }
}