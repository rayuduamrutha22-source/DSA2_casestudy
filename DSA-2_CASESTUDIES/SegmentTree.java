
public class SegmentTree {

    static int tree[] = new int[100];

    static void build(int arr[], int node, int start, int end) {

        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = (start + end) / 2;

        build(arr, node * 2, start, mid);
        build(arr, node * 2 + 1, mid + 1, end);

        tree[node] = Math.max(tree[node * 2], tree[node * 2 + 1]);
    }

    static int query(int node, int start, int end, int l, int r) {

        if (r < start || l > end)
            return Integer.MIN_VALUE;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return Math.max(
                query(node * 2, start, mid, l, r),
                query(node * 2 + 1, mid + 1, end, l, r));
    }

    public static void main(String args[]) {

        int arr[] = {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1};

        build(arr,1,0,15);

        System.out.println("Maximum Surge Value : "
                + query(1,0,15,0,15));
    }
}

