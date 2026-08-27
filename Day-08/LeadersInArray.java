/*
Problem: Leaders in an Array

Approach:
Assume every element is a leader.
Compare it with all elements to its right.
If a greater than or equal element is found,
it is not a leader.

Time Complexity: O(n²)

Space Complexity: O(1)
*/
public class LeadersInArray {
    public static void main(String[] args) {
        int[] arr  = {8,10,7,8,5,2};
        
        for (int i = 0; i < arr.length; i++) {
            boolean Istrue = true;
            int num = arr[i];
            for (int j = i+1; j < arr.length; j++) {
                if (num<=arr[j]) {
                    Istrue = false;
                    break;
                }
            }
            if (Istrue) {
                System.out.println(num);
            }hchcfdgcfcfcghcgchc
        }
    }    
}