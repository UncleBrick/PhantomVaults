package com.phantomcoder.phantomvaults;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Single source of truth. No magic strings/numbers outside this file.
 */
public final class Constants {
    private Constants() { }

    /** Mod identity */
    public static final String MOD_ID   = "phantomvaults";
    public static final String MOD_NAME = "PhantomVaults";

    /** Logger */
    public static final Logger LOG = LoggerFactory.getLogger(MOD_NAME);

    /** Command roots */
    public static final String CMD_ROOT_SHORT = "pv";
    public static final String CMD_ROOT_LONG  = "phantomvaults";

    /** Vault index rules */
    public static final int MIN_VAULT_INDEX     = 1;
    public static final int DEFAULT_VAULT_INDEX = 1;
    public static final int MAX_VAULT_INDEX     = 9;

    /** UI sizing */
    public static final int ROW_SLOTS          = 9;
    public static final int DEFAULT_VAULT_ROWS = 3;  // 27 slots (MVP)
}
