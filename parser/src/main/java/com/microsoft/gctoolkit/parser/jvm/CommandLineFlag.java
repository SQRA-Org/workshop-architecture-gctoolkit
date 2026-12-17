// Copyright (c) Microsoft Corporation.
// Licensed under the MIT License.
package com.microsoft.gctoolkit.parser.jvm;

public enum CommandLineFlag {

    PRINT_GC_APPLICATION_STOPPED_TIME("PrintGCApplicationStoppedTime"),
    PRINT_GC_APPLICATION_CONCURRENT_TIME("PrintGCApplicationConcurrentTime"),
    PRINT_GC_TIME_STAMPS("PrintGCTimeStamps"),
    PRINT_GC_DETAILS("PrintGCDetails"),
    PRINT_GC_CAUSE("PrintGCCause"),
    PRINT_TENURING_DISTRIBUTION("PrintTenuringDistribution"),
    PRINT_ADAPTIVE_SIZE_POLICY("PrintAdaptiveSizePolicy"),
    CMS_SCAVENGE_BEFORE_REMARK("CMSScavengeBeforeRemark"),
    PRINT_HEAP_AT_GC("PrintHeapAtGC"),
    PRINT_REFERENCE_GC("PrintReferenceGC"),
    G1_LOG_LEVEL("G1LogLevel"),
    G1_PRINT_REGION_LIVENESS_INFO("G1PrintRegionLivenessInfo"),
    G1_SUMMARIZE_RSET_STATS("G1SummarizeRSetStats"),
    PRINT_PROMOTION_FAILURE("PrintPromotionFailure"),
    PRINT_FLS_STATISTICS("PrintFLSStatistics");

    public static CommandLineFlag getEnumFromString(String string) {
        String trimmed = string.trim();
        for (CommandLineFlag flag : values()) {
            if (flag.label.equals(trimmed)) {
                return flag;
            }
        }
        return null;
    }

    public static CommandLineFlag fromString(String name) {
        return getEnumFromString(name);
    }

    private final String label;

    CommandLineFlag(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
