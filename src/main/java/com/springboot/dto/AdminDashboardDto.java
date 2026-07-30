package com.springboot.dto;

import java.util.Map;
//สำหรับแสดงสถิติในแดชบอร์ด
public class AdminDashboardDto {
	private long totalUsers;
	private long activeUsers;
	private long totalHouses;
	private long pendingHouses;
	private long approvedHouses;
	private long rejectedHouses;
	private long totalMessages;
	private long unreadMessages;

	// สถิติรายเดือน
	private Map<String, Long> monthlyHousesStats;
	private Map<String, Long> monthlyUsersStats;

	// Top 5 ทำเลยอดนิยม
	private Map<String, Long> popularProvinces;
	private Map<String, Long> popularCategories;

	// Constructors
	public AdminDashboardDto() {
	}

	// Getters and Setters
	public long getTotalUsers() {
		return totalUsers;
	}

	public void setTotalUsers(long totalUsers) {
		this.totalUsers = totalUsers;
	}

	public long getActiveUsers() {
		return activeUsers;
	}

	public void setActiveUsers(long activeUsers) {
		this.activeUsers = activeUsers;
	}

	public long getTotalHouses() {
		return totalHouses;
	}

	public void setTotalHouses(long totalHouses) {
		this.totalHouses = totalHouses;
	}

	public long getPendingHouses() {
		return pendingHouses;
	}

	public void setPendingHouses(long pendingHouses) {
		this.pendingHouses = pendingHouses;
	}

	public long getApprovedHouses() {
		return approvedHouses;
	}

	public void setApprovedHouses(long approvedHouses) {
		this.approvedHouses = approvedHouses;
	}

	public long getRejectedHouses() {
		return rejectedHouses;
	}

	public void setRejectedHouses(long rejectedHouses) {
		this.rejectedHouses = rejectedHouses;
	}

	public long getTotalMessages() {
		return totalMessages;
	}

	public void setTotalMessages(long totalMessages) {
		this.totalMessages = totalMessages;
	}

	public long getUnreadMessages() {
		return unreadMessages;
	}

	public void setUnreadMessages(long unreadMessages) {
		this.unreadMessages = unreadMessages;
	}

	public Map<String, Long> getMonthlyHousesStats() {
		return monthlyHousesStats;
	}

	public void setMonthlyHousesStats(Map<String, Long> monthlyHousesStats) {
		this.monthlyHousesStats = monthlyHousesStats;
	}

	public Map<String, Long> getMonthlyUsersStats() {
		return monthlyUsersStats;
	}

	public void setMonthlyUsersStats(Map<String, Long> monthlyUsersStats) {
		this.monthlyUsersStats = monthlyUsersStats;
	}

	public Map<String, Long> getPopularProvinces() {
		return popularProvinces;
	}

	public void setPopularProvinces(Map<String, Long> popularProvinces) {
		this.popularProvinces = popularProvinces;
	}

	public Map<String, Long> getPopularCategories() {
		return popularCategories;
	}

	public void setPopularCategories(Map<String, Long> popularCategories) {
		this.popularCategories = popularCategories;
	}
}