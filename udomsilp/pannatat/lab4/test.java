package udomsilp.pannatat.lab4;

public class test {
    public static void main(String[] args) {
        int[] test = {6,7,9,45,3,2,9};
        sortAscending(test);
        for (int i = 0;i < test.length ;i++ ) {
        System.out.print(test[i] + " ");
        }
    }
    public static int[] sortAscending(int[] values) {
        int lastIndex = values.length-1;
        for (int lastplace = lastIndex;lastplace >= 1;lastplace--) {
            int maxLoc = 0;
            for (int j = 1;j <= lastplace; j++) {
                if (values[j] > values[maxLoc])
                    maxLoc = j;
            }
            int tmp = values[lastplace];
            values[lastplace] = values[maxLoc];
            values[maxLoc] = tmp;
        }return values;

    }
}
