class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> processed = new HashSet<>();

        while(n != 1)
        {
            if(processed.contains(n))
                return false;

            processed.add(n);

            int sum = 0;

            while(n > 0){
                int a = n%10;
                sum += a*a;
                n = n/10;
            }
            n = sum;
        }
        return true;
    }
}
