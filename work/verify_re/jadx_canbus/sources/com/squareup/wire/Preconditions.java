package com.squareup.wire;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class Preconditions {
    private Preconditions() {
    }

    static void checkNotNull(Object obj, String str) {
        Objects.requireNonNull(obj, str);
    }
}
