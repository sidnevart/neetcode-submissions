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
        if (intervals.size() == 0){
            return 0;
        }
        intervals.sort((a,b) -> Integer.compare(a.start, b.start));

        PriorityQueue<Integer> roomsBooked = new PriorityQueue<>();
        int rooms = 1;

        for (int i = 0; i < intervals.size(); i++){
            while (!roomsBooked.isEmpty() && roomsBooked.peek() <= intervals.get(i).start){
                roomsBooked.poll();
            }
            roomsBooked.offer(intervals.get(i).end);
            rooms = Math.max(rooms, roomsBooked.size());
        }
        return rooms;
    }
}
