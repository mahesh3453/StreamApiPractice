package com.nit.StreamAPI;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Task67 {
	public static void main(String[] args) {
		/*
		 * Sort a Map by values
		 * Input: Map<String, Integer> = {"apple":50, "banana":20, "cherry":100}
		 * Task: Sort by value descending using stream + LinkedHashMap
		 * */
		
		Map<String, Integer> map = Map.of("apple",50, "banana",20, "cherry",100);
		
//		Map<Object, Object> sortedByValues = map.
//				entrySet().
//				stream().map(e -> e.getValue()).sorted(Integer::compareTo).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		
		Map<String,Integer> sortedMap = map.entrySet().stream().
				sorted(Map.Entry.<String,Integer>comparingByValue().reversed()).
				collect(Collectors.toMap(
						Map.Entry::getKey,
						Map.Entry::getValue,
						(oldValue, newValue) -> oldValue,
						LinkedHashMap::new
						));
		
		System.out.println(sortedMap);
	}
}
