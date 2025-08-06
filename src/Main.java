import java.util.*;

public class Main {

    static class MedianFinder {
        PriorityQueue<Integer> leftHalf;
        PriorityQueue<Integer> rightHalf;

        public MedianFinder() {
            leftHalf = new PriorityQueue<>((a, b) -> b - a);
            rightHalf = new PriorityQueue<>();
        }

        public void addNumber(int num) {
            leftHalf.add(num);
            rightHalf.add(leftHalf.poll());

            if (leftHalf.size() < rightHalf.size()) {
                leftHalf.add(rightHalf.poll());
            }
        }

        public double findMedian() {
            if (leftHalf.size() > rightHalf.size()) {
                return leftHalf.peek();
            } else {
                return (leftHalf.peek() + rightHalf.peek()) / 2.0;
            }
        }

        public void showDetailedStatus(int step, int addedNumber) {
            System.out.println("ADDIM " + step + " - " + addedNumber + " əlavə edildi");

            List<Integer> leftSorted = new ArrayList<>(leftHalf);
            leftSorted.sort((a, b) -> b - a);

            List<Integer> rightSorted = new ArrayList<>(rightHalf);
            rightSorted.sort((a, b) -> a - b);

            System.out.println("Sol yarı (kiçik elementlər): " + leftSorted + " - size: " + leftHalf.size());
            System.out.println("Sağ yarı (böyük elementlər): " + rightSorted + " - size: " + rightHalf.size());

            if (!leftHalf.isEmpty()) {
                System.out.println("Sol yarının ən böyüyü: " + leftHalf.peek());
            }
            if (!rightHalf.isEmpty()) {
                System.out.println("Sağ yarının ən kiçiyi: " + rightHalf.peek());
            }

            List<Integer> allElements = new ArrayList<>();
            allElements.addAll(leftHalf);
            allElements.addAll(rightHalf);
            Collections.sort(allElements);
            System.out.println("Bütün elementlər sıralı: " + allElements);

            double median = findMedian();
            if (leftHalf.size() > rightHalf.size()) {
                System.out.println("Tək sayda element (" + (leftHalf.size() + rightHalf.size()) + ")");
                System.out.println("Median = Sol yarının ən böyüyü = " + median);
            } else {
                System.out.println("Cüt sayda element (" + (leftHalf.size() + rightHalf.size()) + ")");
                System.out.println("Median = (" + leftHalf.peek() + " + " + rightHalf.peek() + ") / 2 = " + median);
            }

            System.out.println("Median: " + median);
            System.out.println("─".repeat(50));
        }
    }

    public static void explainTest3() {
        MedianFinder finder = new MedianFinder();
        int[] numbers = {10, 5, 15, 3, 20, 8, 12};

        for (int i = 0; i < numbers.length; i++) {
            finder.addNumber(numbers[i]);
            finder.showDetailedStatus(i + 1, numbers[i]);
        }

        List<Integer> sorted = new ArrayList<>();
        for (int num : numbers) sorted.add(num);
        Collections.sort(sorted);
    }

    public static void main(String[] args) {
        explainTest3();
    }
}