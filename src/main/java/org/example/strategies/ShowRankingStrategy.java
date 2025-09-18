package org.example.strategies;

import org.example.entity.ShowSlot;

import java.util.List;
import java.util.Map;

public interface ShowRankingStrategy {
    List<Map.Entry<String, ShowSlot>> rank(Map<String, ShowSlot> slots);
}

