package com.LLD.LLDPractice.ThreadSafeLRU;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@AllArgsConstructor
@Data
public class Node {
    private  String key;
    private  Long value;
    private  Node next;
    private  Node prev;
    private  Date expiresAt;

}
