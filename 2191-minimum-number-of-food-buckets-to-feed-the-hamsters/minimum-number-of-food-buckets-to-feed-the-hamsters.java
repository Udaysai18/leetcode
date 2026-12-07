
class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 'H') {

                // Already has a bucket nearby
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }

                if (i + 1 < arr.length && arr[i + 1] == 'B') {
                    continue;
                }

                // Place bucket on right side
                if (i + 1 < arr.length && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    count++;
                }

                // Otherwise place bucket on left side
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    count++;
                }

                else {
                    return -1;
                }
            }
        }

        return count;
    }
}
