package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * https://leetcode.com/problems/earliest-signal-activation-times/
 *
 * Event-driven simulation (Dijkstra-style) over signal arrivals, processed in chronological order with a min-heap of (node, arrivalTime):
 * - Seed the heap with the arrivals along node 0's outgoing edges; node 0 is active at time 0 regardless of requiredSignals[0].
 * - Each polled event is one signal arriving at a node, so it decrements that node's remaining requirement. Because a neighbour
 *   activates (and transmits) at most once and parallel edges are forbidden, every event comes from a distinct incoming neighbour,
 *   so counting events is the same as counting distinct senders.
 * - The decrement that brings the requirement to 0 happens at the earliest time t at which enough signals have arrived, because
 *   events leave the heap in non-decreasing time order. That t is the activation time, and the node pushes t + delay for each
 *   outgoing edge.
 * - Once a node is active (dist[v] is finalised), any later arrival has a larger time and is skipped, so each node fans out at most
 *   once and each edge produces at most one event.
 * Nodes still at the sentinel when the heap drains never collect enough signals and get -1. Times use long, since delays go up to
 * 1e9 along paths of up to 1e5 edges.
 *
 * TC: O((n + m) log m) SC: O(n + m)
 * #graph #heap-priority-queue #shortest-path #simulation #medium
 */

class EarliestSignalActivationTimes {
  final long SENTINEL = (long)1e15+1;
  public long[] earliestActivationTimes(final int n, int[][] edges, int[] requiredSignals) {
    long []res = new long[n];
    Arrays.fill(res, SENTINEL); res[0] = 0;
    Map<Integer, List<int[]>> em = new HashMap<>();
    for(int i=0; i<n; i++){
      em.putIfAbsent(i, new ArrayList<>());
    }
    for(int []edge: edges) {
      em.get(edge[0]).add(new int[]{edge[1], edge[2]});
    }
    bfs(em, res, requiredSignals);
    for(int i=0; i<n; i++) if(res[i] == SENTINEL) res[i] = -1;
    return res;
  }
  private void bfs(Map<Integer, List<int[]>> em, long []dist, int []reqSig){
    Queue<long[]> movetonext = new PriorityQueue<>((a,b)->Long.compare(a[1], b[1]));
    Map<Integer, Set<Integer>> signalsrcv = new HashMap<>();
    for(int i=0; i<reqSig.length; i++) signalsrcv.putIfAbsent(i, new HashSet<>());

    // movetonext.offer(new long[]{0, 0/*, -1*/});
    for(int []edge:em.get(0)) movetonext.offer(new long[]{edge[0],edge[1]/*, -1*/});
    while(!movetonext.isEmpty()){
      long []curr = movetonext.poll();
      int currnode = (int)curr[0];
      long currdist = curr[1];
      // if(currnode == dist.length-1) return;
      // if(dist[currnode] < currdist) continue;
      if(dist[currnode] < currdist) continue;
      // int prevnode = (int)curr[2];

      // not the sources, but number of signals. must happen only once
      //if(signalsrcv.get(currnode).has(prevnode))
      // signalsrcv.get(currnode).add(prevnode);      
      // if(currnode != 0 && signalsrcv.get(currnode).size() < reqSig[currnode]) continue;
      if(--reqSig[currnode] == 0) {
        dist[currnode] = currdist;
        for(int []next: em.get(currnode)){
          if(dist[next[0]] < next[1]+currdist) continue;
          movetonext.offer(new long[]{next[0], next[1]+currdist});
        }
      }
    }
  }
}
