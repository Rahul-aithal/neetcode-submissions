/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        if (intervals.size() <= 0)
            return 0;

        intervals.sort((a, b) -> Integer.compare(a.start, b.start));
        PriorityQueue<Interval> rooms =
            new PriorityQueue<>((a, b) -> Integer.compare(a.end, b.end));
        rooms.offer(intervals.get(0));

        for (int i = 1; i < intervals.size(); i++) {
            Interval top = rooms.peek();
            if (top.end <= intervals.get(i).start) {
                rooms.poll();
            } 
            rooms.offer(intervals.get(i));
        }
        return rooms.size();
    }
}
