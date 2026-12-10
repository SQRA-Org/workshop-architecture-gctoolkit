// Copyright (c) Microsoft Corporation.
// Licensed under the MIT License.
package com.microsoft.gctoolkit.event;

/**
 * Representation of GC Collection Events
 */
public enum GarbageCollectionTypes implements LabelledGCEventType {

    GC("GC"),
    YOUNG("Young"),
    FULL_GC("Full GC"),
    FULL("Full GC"),
    SYSTEM_GC("System.gc()"),
    PS_YOUNG_GEN("PSYoungGen"),
    SCAVENGE_BEFORE_FULL("PSYoungGen (System)"),
    PS_FULL("PSFull"),
    DEF_NEW("DefNew"),
    PAR_NEW("ParNew"),
    PAR_NEW_PROMOTION_FAILED("ParNew (promotion failed)"),
    CONCURRENT_MODE_FAILURE("Concurrent mode failure"),
    CONCURRENT_MODE_INTERRUPTED("Concurrent mode interrupted"),
    INITIAL_MARK("Initial mark"),
    INITIAL_MARK_PAUSE("Initial Mark"),
    REMARK("Remark"),
    CONCURRENT_PHASE("CMS Concurrent Phase"),
    CMS_PAUSE_PHASE("CMS Pause Phase"),
    CONCURRENT_MARK("Concurrent mark"),
    MARK("Mark"),
    CONCURRENT_PRECLEAN("Concurrent preclean"),
    //G1ConcurrentPreclean("Preclean"),
    ABORTABLE_PRECLEAN("Concurrent abortable preclean"),
    CONCURRENT_SWEEP("Concurrent sweep"),
    CONCURRENT_RESET("Concurrent reset"),
    MIXED("Mixed"),
    //G1GCFull("G1GC Full"),
    CONCURRENT_CYCLE("Concurrent Cycle"),
    CONCURRENT_CLEAR_CLAIMED_MARKS("Clear Claimed Marks"),
    CONCURRENT_SCAN_ROOT_REGIONS("Scan Root Regions"),
    //ConcurrentMarkFromRoots("Mark From Roots"),
    CONCURRENT_CREATE_LIVE_DATA("Create Live Data"),
    CONCURRENT_COMPLETE_CLEANUP("Complete Cleanup"),
    CONCURRENT_CLEANUP_FOR_NEXT_MARK("Cleanup for Next Mark"),
    CONCURRENT_STRING_DEDUPLICATION("G1GC Concurrent String deduplication"),
    CONCURRENT_ROOT_REGION_SCAN("G1GC Root Region Scan"),
    G1GC_CONCURRENT_UNDO_CYCLE("Concurrent Undo Cycle"),
    G1GC_REMARK("G1GC Remark"),
    G1GC_CLEANUP("G1GC Cleanup"),
    G1GC_CONCURRENT_CLEANUP("G1GC concurrent cleanup"),
    G1_CONCURRENT_MARK_RESET_FOR_OVERFLOW("G1GC Concurrent Mark Reset for Overflow"),
    G1_CONCURRENT_REBUILD_REMEMBERED_SETS("Rebuild Remembered Sets"),
    G1GC_YOUNG_INITIAL_MARK("G1GC Young Initial mark"),
    G1GC_MIXED_INITIAL_MARK("G1GC Mixed Initial mark"),
    G1GC_CONCURRENT_MARK("G1GC Concurrent mark"),
    G1GC_FULL("Full"),
    G1_TRAP("G1GC Trap"),
    UNKNOWN("Unknown"),
    ZGC_FULL("ZGC Full"),
    ZGC_MAJOR_OLD("ZGC Major Old"),
    ZGC_MAJOR_YOUNG("ZGC Major Young"),
    ZGC_MINOR_YOUNG("ZGC Minor Young"),
    SHENANDOAH("Shenandoah");

    private final String label;

    GarbageCollectionTypes(String label) {
        this.label = label;
    }

    public static GarbageCollectionTypes fromLabel(String label) {
        return LabelledGCEventType.fromLabel(GarbageCollectionTypes.class, label);
    }

    public String getLabel() {
        return label;
    }
}
