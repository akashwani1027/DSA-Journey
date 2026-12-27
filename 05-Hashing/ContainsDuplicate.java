
Problem List








avatar
Avatar
AKASH WANI
Access all features with our Premium subscription!
myLists
My Lists
favorites
Favorites
notebook
Notes
progress
Progress
points
Points
Try New Features
Orders
My Playgrounds
Settings
Appearance
Sign Out
Description
Description
Accepted
Editorial
Editorial
Solutions
Solutions
Submissions
Submissions
Code
Code
Code Sample


Testcase
Testcase
Test Result
Accepted
0 ms
Case 1
Case 2
Case 3
Input
nums =
[1,2,3,1]
Output
true
Expected
true
Contribute a testcase
All Submissions

Accepted
80 / 80 testcases passed
AKASH WANI
AKASH WANI
submitted at Dec 27, 2026 11:41


1024
Go Premium and Save 56%
✨ Unlock the full LeetCode experience for just ₹666.58/mo.
Runtime
18
ms
Beats
77.83%
Memory
107.58
MB
Beats
59.03%
Code
Java
import java.util.*;
import java.util.HashSet;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet <Integer> set = new HashSet<>(); 

        for (int num:nums ){
            if (set.contains(num)){
                return true;
            }
            set.add(num);
        }
        return false;
    }
}
View less
 
More challenges
219. Contains Duplicate II
220. Contains Duplicate III
3438. Find Valid Pair of Adjacent Digits in String

Write your notes here

Select related tags
0/5
Runtime: 18ms


java
class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet <Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(set.contains(nums[i])){
                return true;
            }
            set.add(nums[i]);
        }
        return false;
    }
}
Search questions


