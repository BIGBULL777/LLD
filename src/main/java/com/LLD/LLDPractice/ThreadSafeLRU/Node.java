package com.LLD.LLDPractice.ThreadSafeLRU;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Node {
    private String key;
    private Long value;
    private Node next;
    private Node prev;

}
