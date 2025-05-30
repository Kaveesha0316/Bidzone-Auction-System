package com.example.ee.core.model;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Validate {
    public static List<AutoBidConfiger> sortBidConfigs(List<AutoBidConfiger> autoBidders) {
        return autoBidders.stream()
                .sorted(Comparator
                        .comparing(AutoBidConfiger::getRegisteredAt)
                        .thenComparing(AutoBidConfiger::getUserId))
                .collect(Collectors.toList());
    }
}
