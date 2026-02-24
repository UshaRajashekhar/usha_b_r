package com.usha.collection;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueClass {
	public static void main(String[] args) {
		Queue<Integer> q= new PriorityQueue<>();
		q.offer(10);
		q.offer(50);
		q.offer(100);
		q.offer(210);
		q.add(500);
		q.add(20);
		for(Integer i:q) {
			System.out.println(i);
		}
		System.out.println(q);
		System.out.println(q.poll());
		System.out.println(q);
		
		System.out.println(q.peek());
		System.out.println(q.element());
		q.remove();
		System.out.println(q);
		
		System.out.println("===Dequeue====");
		Deque<Integer> dequeue= new ArrayDeque<>();
		dequeue.add(50);
		dequeue.add(250);
		dequeue.add(10);
		dequeue.add(80);
		System.out.println(dequeue);
		dequeue.addFirst(500);
		dequeue.addLast(65);
		System.out.println(dequeue);
		dequeue.offerFirst(75);
		System.out.println(dequeue);
		System.out.println(dequeue.pollLast());
		System.out.println(dequeue.pollFirst());
		dequeue.removeLast();
		System.out.println(dequeue);
		//dequeue.removeAll(dequeue);
		//System.out.println(dequeue);
		//System.out.println(	dequeue.poll());
		//System.out.println(dequeue.remove());
		dequeue.push(55);
		System.out.println(dequeue);
		System.out.println(dequeue.pop());



	
		

	}

}
