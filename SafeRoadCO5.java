
import java.util.*;

class Accident {
    int id;
    String location;
    int severity;

    Accident(int id, String location, int severity) {
        this.id = id;
        this.location = location;
        this.severity = severity;
    }
}

public class SafeRoadCO5 {

    static void mergeSort(Accident arr[], int l, int r) {

        if (l < r) {

            int m = (l + r) / 2;

            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);

            merge(arr, l, m, r);
        }
    }

    static void merge(Accident arr[], int l, int m, int r) {

        int n1 = m - l + 1;
        int n2 = r - m;

        Accident L[] = new Accident[n1];
        Accident R[] = new Accident[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[l + i];

        for (int j = 0; j < n2; j++)
            R[j] = arr[m + 1 + j];

        int i = 0, j = 0, k = l;

        while (i < n1 && j < n2) {

            if (L[i].severity >= R[j].severity)
                arr[k++] = L[i++];
            else
                arr[k++] = R[j++];
        }

        while (i < n1)
            arr[k++] = L[i++];

        while (j < n2)
            arr[k++] = R[j++];
    }

    public static void main(String[] args) {

        Accident accidents[] = {
                new Accident(101, "Ring Road", 85),
                new Accident(102, "Highway", 95),
                new Accident(103, "Junction", 70),
                new Accident(104, "Airport Road", 90),
                new Accident(105, "Market Area", 60)
        };

        System.out.println("SafeRoad Accident Ranking System\n");

        mergeSort(accidents, 0, accidents.length - 1);

        System.out.println("Ranked Accident Records:\n");

        for (Accident a : accidents) {

            System.out.println(
                    "ID: " + a.id +
                    " Location: " + a.location +
                    " Severity: " + a.severity);
        }
    }
}