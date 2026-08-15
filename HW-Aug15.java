public class HW-Aug15{

// Memoization Problem (energy value stations question)

public static int maxSum(int N, int[]e){
   
    int current = e[0]; // the max sum ending at this particular station
    int max = e[0]; // the max sum of the entire run

    for (int i = 1; i < N; i++) {
        current = Math.max(e[i], current + e[i]); // finding the bigger of the two throughout all of the stations up till station i
        max = Math.max(max, current); // finding the bigger of the two through the max's of all values of e
    }

      return max; // O(n) runtime
   }
   
// Best Harvest Window Problem (sliding windows)

public static int bestHarvest(int N, int K, int[]y){
   
   int current = 0;
   int max = 0;
   
   for(int i = 0; i < K; i++){
      current += y[i];
      }
      
       max = current;

   for(int j = 0; j < (N-K); j++){
      current = current - y[j] + y[K + j];
      max = Math.max(max, current);
      }
      
   return max; // O(n) runtime
   
   }
   
// Coldest Week Problem (sliding windows)

public static int coldestWeek(int N, int K, int[]t){
   
   int current = 0;
   int max = 0;
   
   for(int i = 0; i < K; i++){
      current += t[i];
      }
      
       min = current;

   for(int j = 0; j < (N-K); j++){
      current = current - t[j] + t[K + j];
      min = Math.min(min, current);
      }
      
   return min; // O(n) runtime
   
   }

}
