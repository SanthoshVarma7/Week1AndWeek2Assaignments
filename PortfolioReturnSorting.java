import java.util.Random;

public class PortfolioReturnSorting {

    static class Asset {
        String name;
        double returnRate;
        double volatility;

        Asset(String name, double returnRate, double volatility) {
            this.name = name;
            this.returnRate = returnRate;
            this.volatility = volatility;
        }

        public String toString() {
            return name + ":" + returnRate + "% (vol=" + volatility + ")";
        }
    }

    static void mergeSort(Asset[] arr, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    static void merge(Asset[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Asset[] L = new Asset[n1];
        Asset[] R = new Asset[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i].returnRate <= R[j].returnRate) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    static final int INSERTION_THRESHOLD = 10;
    static Random rand = new Random();

    static void quickSort(Asset[] arr, int low, int high) {
        if (high - low <= INSERTION_THRESHOLD) {
            insertionSort(arr, low, high);
            return;
        }
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    static int partition(Asset[] arr, int low, int high) {
        int pivotIndex = medianOfThree(arr, low, high);
        swap(arr, pivotIndex, high);

        Asset pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (isBetter(arr[j], pivot)) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    static boolean isBetter(Asset a, Asset b) {
        if (a.returnRate != b.returnRate) return a.returnRate > b.returnRate;
        return a.volatility < b.volatility;
    }

    static void insertionSort(Asset[] arr, int low, int high) {
        for (int i = low + 1; i <= high; i++) {
            Asset key = arr[i];
            int j = i - 1;
            while (j >= low && !isBetter(arr[j], key)) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    static int medianOfThree(Asset[] arr, int low, int high) {
        int mid = low + (high - low) / 2;

        Asset a = arr[low];
        Asset b = arr[mid];
        Asset c = arr[high];

        if (a.returnRate > b.returnRate) {
            if (b.returnRate > c.returnRate) return mid;
            else if (a.returnRate > c.returnRate) return high;
            else return low;
        } else {
            if (a.returnRate > c.returnRate) return low;
            else if (b.returnRate > c.returnRate) return high;
            else return mid;
        }
    }

    static void swap(Asset[] arr, int i, int j) {
        Asset temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        Asset[] assets1 = {
                new Asset("AAPL", 12, 5),
                new Asset("TSLA", 8, 7),
                new Asset("GOOG", 15, 6)
        };

        Asset[] assets2 = assets1.clone();

        mergeSort(assets1, 0, assets1.length - 1);
        System.out.println("Merge Sort (ASC):");
        printArray(assets1);

        quickSort(assets2, 0, assets2.length - 1);
        System.out.println("\nQuick Sort (DESC + VOL ASC):");
        printArray(assets2);
    }

    static void printArray(Asset[] arr) {
        for (Asset a : arr) System.out.println(a);
    }
}
