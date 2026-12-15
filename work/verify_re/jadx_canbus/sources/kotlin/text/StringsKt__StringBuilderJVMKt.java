package kotlin.text;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringBuilderJVM.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0005\n\u0002\u0010\u0019\n\u0002\u0010\u0006\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u0002\u001a\u001d\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u001f\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00060\u0001j\u0002`\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0005H\u0087\b\u001a\u0012\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u0007\u001a\u001f\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0087\b\u001a\u001f\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\tH\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\nH\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\u000bH\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\fH\u0087\b\u001a\u001f\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0005H\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\rH\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\u000eH\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\u000fH\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\u0010H\u0087\b\u001a\u001d\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0003\u001a\u00020\u0011H\u0087\b\u001a\u001f\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0012H\u0087\b\u001a%\u0010\u0000\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u00072\u000e\u0010\u0003\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007H\u0087\b\u001a\u0014\u0010\u0013\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u0007H\u0007\u001a!\u0010\u0014\u001a\u00020\u0015*\u00060\u0006j\u0002`\u00072\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\n¨\u0006\u0017"}, d2 = {"appendln", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "value", "", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Ljava/lang/StringBuffer;", "", "", "", "", "", "", "", "", "", "", "clear", "set", "", "index", "kotlin-stdlib"}, k = 5, mv = {1, 1, 13}, xi = 1, xs = "kotlin/text/StringsKt")
class StringsKt__StringBuilderJVMKt extends StringsKt__RegexExtensionsKt {
    private static final void set(StringBuilder receiver$0, int i, char c) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        receiver$0.setCharAt(i, c);
    }

    public static final StringBuilder clear(StringBuilder receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        receiver$0.setLength(0);
        return receiver$0;
    }

    public static final Appendable appendln(Appendable receiver$0) throws IOException {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        Appendable appendableAppend = receiver$0.append(SystemProperties.LINE_SEPARATOR);
        Intrinsics.checkExpressionValueIsNotNull(appendableAppend, "append(SystemProperties.LINE_SEPARATOR)");
        return appendableAppend;
    }

    private static final Appendable appendln(Appendable appendable, CharSequence charSequence) throws IOException {
        Appendable appendableAppend = appendable.append(charSequence);
        Intrinsics.checkExpressionValueIsNotNull(appendableAppend, "append(value)");
        return StringsKt.appendln(appendableAppend);
    }

    private static final Appendable appendln(Appendable appendable, char c) throws IOException {
        Appendable appendableAppend = appendable.append(c);
        Intrinsics.checkExpressionValueIsNotNull(appendableAppend, "append(value)");
        return StringsKt.appendln(appendableAppend);
    }

    public static final StringBuilder appendln(StringBuilder receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        StringBuilder sbAppend = receiver$0.append(SystemProperties.LINE_SEPARATOR);
        Intrinsics.checkExpressionValueIsNotNull(sbAppend, "append(SystemProperties.LINE_SEPARATOR)");
        return sbAppend;
    }

    private static final StringBuilder appendln(StringBuilder sb, StringBuffer stringBuffer) {
        StringBuilder sbAppend = sb.append(stringBuffer);
        Intrinsics.checkExpressionValueIsNotNull(sbAppend, "append(value)");
        return StringsKt.appendln(sbAppend);
    }

    private static final StringBuilder appendln(StringBuilder sb, CharSequence charSequence) {
        StringBuilder sbAppend = sb.append(charSequence);
        Intrinsics.checkExpressionValueIsNotNull(sbAppend, "append(value)");
        return StringsKt.appendln(sbAppend);
    }

    private static final StringBuilder appendln(StringBuilder sb, String str) {
        StringBuilder sbAppend = sb.append(str);
        Intrinsics.checkExpressionValueIsNotNull(sbAppend, "append(value)");
        return StringsKt.appendln(sbAppend);
    }

    private static final StringBuilder appendln(StringBuilder sb, Object obj) {
        StringBuilder sbAppend = sb.append(obj);
        Intrinsics.checkExpressionValueIsNotNull(sbAppend, "append(value)");
        return StringsKt.appendln(sbAppend);
    }

    private static final StringBuilder appendln(StringBuilder sb, StringBuilder sb2) {
        StringBuilder sbAppend = sb.append((CharSequence) sb2);
        Intrinsics.checkExpressionValueIsNotNull(sbAppend, "append(value)");
        return StringsKt.appendln(sbAppend);
    }

    private static final StringBuilder appendln(StringBuilder sb, char[] cArr) {
        StringBuilder sbAppend = sb.append(cArr);
        Intrinsics.checkExpressionValueIsNotNull(sbAppend, "append(value)");
        return StringsKt.appendln(sbAppend);
    }

    private static final StringBuilder appendln(StringBuilder sb, char c) {
        StringBuilder sbAppend = sb.append(c);
        Intrinsics.checkExpressionValueIsNotNull(sbAppend, "append(value)");
        return StringsKt.appendln(sbAppend);
    }

    private static final StringBuilder appendln(StringBuilder sb, boolean z) {
        StringBuilder sbAppend = sb.append(z);
        Intrinsics.checkExpressionValueIsNotNull(sbAppend, "append(value)");
        return StringsKt.appendln(sbAppend);
    }

    private static final StringBuilder appendln(StringBuilder sb, int i) {
        StringBuilder sbAppend = sb.append(i);
        Intrinsics.checkExpressionValueIsNotNull(sbAppend, "append(value)");
        return StringsKt.appendln(sbAppend);
    }

    private static final StringBuilder appendln(StringBuilder sb, short s) {
        StringBuilder sbAppend = sb.append((int) s);
        Intrinsics.checkExpressionValueIsNotNull(sbAppend, "append(value.toInt())");
        return StringsKt.appendln(sbAppend);
    }

    private static final StringBuilder appendln(StringBuilder sb, byte b) {
        StringBuilder sbAppend = sb.append((int) b);
        Intrinsics.checkExpressionValueIsNotNull(sbAppend, "append(value.toInt())");
        return StringsKt.appendln(sbAppend);
    }

    private static final StringBuilder appendln(StringBuilder sb, long j) {
        StringBuilder sbAppend = sb.append(j);
        Intrinsics.checkExpressionValueIsNotNull(sbAppend, "append(value)");
        return StringsKt.appendln(sbAppend);
    }

    private static final StringBuilder appendln(StringBuilder sb, float f) {
        StringBuilder sbAppend = sb.append(f);
        Intrinsics.checkExpressionValueIsNotNull(sbAppend, "append(value)");
        return StringsKt.appendln(sbAppend);
    }

    private static final StringBuilder appendln(StringBuilder sb, double d) {
        StringBuilder sbAppend = sb.append(d);
        Intrinsics.checkExpressionValueIsNotNull(sbAppend, "append(value)");
        return StringsKt.appendln(sbAppend);
    }
}
