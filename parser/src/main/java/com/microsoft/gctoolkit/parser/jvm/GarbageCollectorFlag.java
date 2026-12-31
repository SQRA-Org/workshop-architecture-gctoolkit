// Copyright (c) Microsoft Corporation.
// Licensed under the MIT License.
package com.microsoft.gctoolkit.parser.jvm;


public enum GarbageCollectorFlag {

    USE_G1_GC("UseG1GC", "UseG1GC"),
    USE_PAR_NEW_GC("UseParNewGC ", "UseParNewGC"),
    USE_CONC_MARK_SWEEP_GC("UseConcMarkSweepGC", "UseConcMarkSweepGC"),
    USE_PARALLEL_GC("UseParallelGC", "UseParallelGC"),
    USE_PARALLEL_OLD_GC("UseParallelOldGC", "UseParallelOldGC"),
    USE_SERIAL_GC("UseSerialGC", "UseSerialGC"),
    CMS_INCREMENTAL_MODE("CMSIncrementalMode", "CMSIncrementialMode");

    public static GarbageCollectorFlag getEnumFromString(String string) {
        if (string == null) {
            return null;
        }
        String trimmed = string.trim();
        for (GarbageCollectorFlag flag : values()) {
            if (flag.flagName.equals(trimmed)) {
                return flag;
            }
        }
        return null;
    }

    public static GarbageCollectorFlag fromString(String name) {
        return getEnumFromString(name);
    }

    private final String label;
    private final String flagName;

    GarbageCollectorFlag(String label, String flagName) {
        this.label = label;
        this.flagName = flagName;
    }

    public String getLabel() {
        return label;
    }

}
