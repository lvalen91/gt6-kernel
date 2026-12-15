package com.opensource.svgaplayer.entities;

import android.graphics.Path;
import kotlin.Metadata;

/* JADX INFO: compiled from: SVGAVideoShapeEntity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"sharedPath", "Landroid/graphics/Path;", "getSharedPath", "()Landroid/graphics/Path;", "library_release"}, k = 2, mv = {1, 1, 13})
public final class SVGAVideoShapeEntityKt {
    private static final Path sharedPath = new Path();

    public static final Path getSharedPath() {
        return sharedPath;
    }
}
