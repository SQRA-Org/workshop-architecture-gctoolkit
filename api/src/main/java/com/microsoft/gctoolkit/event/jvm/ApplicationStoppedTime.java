// Copyright (c) Microsoft Corporation.
// Licensed under the MIT License.
package com.microsoft.gctoolkit.event.jvm;

import com.microsoft.gctoolkit.time.DateTimeStamp;

public class ApplicationStoppedTime extends JVMEvent {

    private static final double NO_TTSP = -1.0d; // negative times.. don't make sense
    private final double timeToStopThreads;
    private final VMOperations safePointReason;
    private final boolean gcPause;

    public ApplicationStoppedTime(DateTimeStamp timeStamp, double duration,
                                  double timeToStopThreads, VMOperations safePointReason) {
        this(timeStamp, duration, timeToStopThreads, safePointReason, safePointReason.isCollection());
    }

    public ApplicationStoppedTime(DateTimeStamp timeStamp, double duration, boolean gcPause) {
        this(timeStamp, duration, NO_TTSP, gcPause);
    }

    public ApplicationStoppedTime(DateTimeStamp timeStamp, double duration,
                                  double timeToStopThreads, boolean gcPause) {
        this(timeStamp, duration, timeToStopThreads, null, gcPause);
    }

    private ApplicationStoppedTime(DateTimeStamp timeStamp, double duration,
                                  double timeToStopThreads,
                                  VMOperations safePointReason,
                                  boolean gcPause) {
        super(timeStamp, duration);
        this.timeToStopThreads = timeToStopThreads;
        this.safePointReason = safePointReason;
        this.gcPause = gcPause;
    }

    public double getTimeToStopThreads() {
        return this.timeToStopThreads;
    }

    public boolean hasTTSP() {
        return timeToStopThreads != NO_TTSP;
    }

    public VMOperations getSafePointReason() {
        return safePointReason;
    }

    public boolean isGCPause() {
        if (safePointReason != null)
            return safePointReason.isCollection();
        return this.gcPause;
    }

    public enum VMOperations {
        BULK_REVOKE_BIAS("BulkRevokeBias", false),
        CGC_OPERATION("CGC_Operation", true),
        CLEANUP("Cleanup", false),
        DEOPTIMIZE("Deoptimize", true),
        ENABLE_BIASED_LOCKING("EnableBiasedLocking", false),
        EXIT("Exit", false),
        G1_COLLECT_FOR_ALLOCATION("G1CollectForAllocation", true),
        REVOKE_BIAS("RevokeBias", false);

        private final String label;
        private final boolean collection;

        public boolean isCollection() {
            return collection;
        }

        VMOperations(String label, boolean collection) {
            this.label = label;
            this.collection = collection;
        }

        public static VMOperations fromString(String label) {
            for (VMOperations operation : values()) {
                if (operation.label.equals(label)) {
                    return operation;
                }
            }
            throw new IllegalArgumentException("Unknown VM operation: " + label);
        }
    }
}
