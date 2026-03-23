package designpattern.creational;

import java.util.Map;

public record ImmutableCarRecord(int doorSize, Map<String, String> details) {
}
