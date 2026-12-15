package com.opensource.svgaplayer.entities;

import android.graphics.Path;
import com.opensource.svgaplayer.utils.SVGAPoint;
import java.util.StringTokenizer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SVGAPathEntity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006J \u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/opensource/svgaplayer/entities/SVGAPathEntity;", "", "originValue", "", "(Ljava/lang/String;)V", "cachedPath", "Landroid/graphics/Path;", "replacedValue", "buildPath", "", "toPath", "operate", "finalPath", "method", "args", "Ljava/util/StringTokenizer;", "library_release"}, k = 1, mv = {1, 1, 13})
public final class SVGAPathEntity {
    private Path cachedPath;
    private final String replacedValue;

    public SVGAPathEntity(String originValue) {
        Intrinsics.checkParameterIsNotNull(originValue, "originValue");
        this.replacedValue = StringsKt.contains$default((CharSequence) originValue, (CharSequence) ",", false, 2, (Object) null) ? StringsKt.replace$default(originValue, ",", " ", false, 4, (Object) null) : originValue;
    }

    public final void buildPath(Path toPath) {
        Intrinsics.checkParameterIsNotNull(toPath, "toPath");
        Path path = this.cachedPath;
        if (path != null) {
            toPath.set(path);
            return;
        }
        Path path2 = new Path();
        StringTokenizer stringTokenizer = new StringTokenizer(this.replacedValue, "MLHVCSQRAZmlhvcsqraz", true);
        String str = "";
        while (stringTokenizer.hasMoreTokens()) {
            String segment = stringTokenizer.nextToken();
            Intrinsics.checkExpressionValueIsNotNull(segment, "segment");
            if (!(segment.length() == 0)) {
                if (SVGAPathEntityKt.VALID_METHODS.contains(segment)) {
                    if (Intrinsics.areEqual(segment, "Z") || Intrinsics.areEqual(segment, "z")) {
                        operate(path2, segment, new StringTokenizer("", ""));
                    }
                    str = segment;
                } else {
                    operate(path2, str, new StringTokenizer(segment, " "));
                }
            }
        }
        this.cachedPath = path2;
        toPath.set(path2);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102  */
    /* JADX WARN: Code duplicated, block: B:62:0x010a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0112  */
    /* JADX WARN: Code duplicated, block: B:67:0x011d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0121  */
    /* JADX WARN: Code duplicated, block: B:70:0x0129  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    private final void operate(Path finalPath, String method, StringTokenizer args) {
        SVGAPoint sVGAPoint;
        int i = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        while (args.hasMoreTokens()) {
            try {
                String s = args.nextToken();
                Intrinsics.checkExpressionValueIsNotNull(s, "s");
                if (!(s.length() == 0)) {
                    if (i == 0) {
                        f = Float.parseFloat(s);
                    }
                    if (i == 1) {
                        f2 = Float.parseFloat(s);
                    }
                    if (i == 2) {
                        f3 = Float.parseFloat(s);
                    }
                    if (i == 3) {
                        f4 = Float.parseFloat(s);
                    }
                    if (i == 4) {
                        f5 = Float.parseFloat(s);
                    }
                    if (i == 5) {
                        f6 = Float.parseFloat(s);
                    }
                    i++;
                }
            } catch (Exception unused) {
            }
        }
        float f7 = f;
        float f8 = f2;
        float f9 = f3;
        float f10 = f4;
        SVGAPoint sVGAPoint2 = new SVGAPoint(0.0f, 0.0f, 0.0f);
        if (Intrinsics.areEqual(method, "M")) {
            finalPath.moveTo(f7, f8);
            sVGAPoint2 = new SVGAPoint(f7, f8, 0.0f);
        } else {
            if (Intrinsics.areEqual(method, "m")) {
                finalPath.rMoveTo(f7, f8);
                sVGAPoint = new SVGAPoint(sVGAPoint2.getX() + f7, sVGAPoint2.getY() + f8, 0.0f);
            }
            if (Intrinsics.areEqual(method, "L")) {
                finalPath.lineTo(f7, f8);
            } else if (Intrinsics.areEqual(method, "l")) {
                finalPath.rLineTo(f7, f8);
            }
            if (Intrinsics.areEqual(method, "C")) {
                finalPath.cubicTo(f7, f8, f9, f10, f5, f6);
            } else if (Intrinsics.areEqual(method, "c")) {
                finalPath.rCubicTo(f7, f8, f9, f10, f5, f6);
            }
            if (Intrinsics.areEqual(method, "Q")) {
                finalPath.quadTo(f7, f8, f9, f10);
            } else if (Intrinsics.areEqual(method, "q")) {
                finalPath.rQuadTo(f7, f8, f9, f10);
            }
            if (Intrinsics.areEqual(method, "H")) {
                finalPath.lineTo(f7, sVGAPoint.getY());
            } else if (Intrinsics.areEqual(method, "h")) {
                finalPath.rLineTo(f7, 0.0f);
            }
            if (Intrinsics.areEqual(method, "V")) {
                finalPath.lineTo(sVGAPoint.getX(), f7);
            } else if (Intrinsics.areEqual(method, "v")) {
                finalPath.rLineTo(0.0f, f7);
            }
            if (Intrinsics.areEqual(method, "Z")) {
                finalPath.close();
            } else if (Intrinsics.areEqual(method, "z")) {
                finalPath.close();
            }
        }
        sVGAPoint = sVGAPoint2;
        if (Intrinsics.areEqual(method, "L")) {
            finalPath.lineTo(f7, f8);
        } else if (Intrinsics.areEqual(method, "l")) {
            finalPath.rLineTo(f7, f8);
        }
        if (Intrinsics.areEqual(method, "C")) {
            finalPath.cubicTo(f7, f8, f9, f10, f5, f6);
        } else if (Intrinsics.areEqual(method, "c")) {
            finalPath.rCubicTo(f7, f8, f9, f10, f5, f6);
        }
        if (Intrinsics.areEqual(method, "Q")) {
            finalPath.quadTo(f7, f8, f9, f10);
        } else if (Intrinsics.areEqual(method, "q")) {
            finalPath.rQuadTo(f7, f8, f9, f10);
        }
        if (Intrinsics.areEqual(method, "H")) {
            finalPath.lineTo(f7, sVGAPoint.getY());
        } else if (Intrinsics.areEqual(method, "h")) {
            finalPath.rLineTo(f7, 0.0f);
        }
        if (Intrinsics.areEqual(method, "V")) {
            finalPath.lineTo(sVGAPoint.getX(), f7);
        } else if (Intrinsics.areEqual(method, "v")) {
            finalPath.rLineTo(0.0f, f7);
        }
        if (Intrinsics.areEqual(method, "Z")) {
            finalPath.close();
        } else if (Intrinsics.areEqual(method, "z")) {
            finalPath.close();
        }
    }
}
