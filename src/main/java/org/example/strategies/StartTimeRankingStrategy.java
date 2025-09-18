package org.example.strategies;

import org.example.entity.ShowSlot;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class StartTimeRankingStrategy implements ShowRankingStrategy {

    @Override
    public List<Map.Entry<String, ShowSlot>> rank(Map<String, ShowSlot> slots) {
        List<Map.Entry<String, ShowSlot>> ranked = new ArrayList<>(slots.entrySet());
        ranked.sort(Comparator.comparing(Map.Entry::getKey));
        return ranked;
    }

}

