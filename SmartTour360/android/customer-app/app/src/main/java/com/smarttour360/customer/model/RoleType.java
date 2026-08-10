package com.smarttour360.customer.model;

/**
 * Enumeration representing the four distinct actor roles supported across
 * the SmartTour360 ecosystem.
 *
 * <p><b>Security Notice:</b> Client-side role selection serves only as a UI navigation preference.
 * Server-side Spring Security + JWT verification is strictly required for authorization.</p>
 */
public enum RoleType {
    /**
     * Tourist / Customer role: Explore, book tours, manage itineraries.
     */
    CUSTOMER,

    /**
     * Transport Driver role: Trip assignments, route navigation, real-time tracking.
     */
    DRIVER,

    /**
     * Tour Guide role: Tour schedules, tourist check-ins, guided experiences.
     */
    GUIDE,

    /**
     * System Administrator role: Operational management, bookings, analytics.
     */
    ADMIN
}
