package com.opensource.svgaplayer.utils.log;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SVGALogger.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0006R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/opensource/svgaplayer/utils/log/SVGALogger;", "", "()V", "mLogger", "Lcom/opensource/svgaplayer/utils/log/ILogger;", "openLog", "", "getSVGALogger", "injectSVGALoggerImp", "logImp", "isOpenLogger", "setSVGALogOpen", "open", "library_release"}, k = 1, mv = {1, 1, 13})
public final class SVGALogger {
    public static final SVGALogger INSTANCE = new SVGALogger();
    private static ILogger mLogger = new DefaultLogCat();
    private static boolean openLog;

    private SVGALogger() {
    }

    public final SVGALogger injectSVGALoggerImp(ILogger logImp) {
        Intrinsics.checkParameterIsNotNull(logImp, "logImp");
        mLogger = logImp;
        return this;
    }

    public final SVGALogger setSVGALogOpen(boolean open) {
        openLog = open;
        return this;
    }

    public final ILogger getSVGALogger() {
        return mLogger;
    }

    public final boolean isOpenLogger() {
        return openLog;
    }
}
