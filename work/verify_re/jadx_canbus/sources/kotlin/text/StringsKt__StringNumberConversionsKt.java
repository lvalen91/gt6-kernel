package kotlin.text;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringNumberConversions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001a\u0013\u0010\n\u001a\u0004\u0018\u00010\b*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u000b\u001a\u001b\u0010\n\u001a\u0004\u0018\u00010\b*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\f\u001a\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u000f\u001a\u001b\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\u0010\u001a\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0013\u001a\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"numberFormatError", "", "input", "", "toByteOrNull", "", "(Ljava/lang/String;)Ljava/lang/Byte;", "radix", "", "(Ljava/lang/String;I)Ljava/lang/Byte;", "toIntOrNull", "(Ljava/lang/String;)Ljava/lang/Integer;", "(Ljava/lang/String;I)Ljava/lang/Integer;", "toLongOrNull", "", "(Ljava/lang/String;)Ljava/lang/Long;", "(Ljava/lang/String;I)Ljava/lang/Long;", "toShortOrNull", "", "(Ljava/lang/String;)Ljava/lang/Short;", "(Ljava/lang/String;I)Ljava/lang/Short;", "kotlin-stdlib"}, k = 5, mv = {1, 1, 13}, xi = 1, xs = "kotlin/text/StringsKt")
class StringsKt__StringNumberConversionsKt extends StringsKt__StringNumberConversionsJVMKt {
    public static final Byte toByteOrNull(String receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        return StringsKt.toByteOrNull(receiver$0, 10);
    }

    public static final Byte toByteOrNull(String receiver$0, int i) {
        int iIntValue;
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        Integer intOrNull = StringsKt.toIntOrNull(receiver$0, i);
        if (intOrNull == null || (iIntValue = intOrNull.intValue()) < -128 || iIntValue > 127) {
            return null;
        }
        return Byte.valueOf((byte) iIntValue);
    }

    public static final Short toShortOrNull(String receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        return StringsKt.toShortOrNull(receiver$0, 10);
    }

    public static final Short toShortOrNull(String receiver$0, int i) {
        int iIntValue;
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        Integer intOrNull = StringsKt.toIntOrNull(receiver$0, i);
        if (intOrNull == null || (iIntValue = intOrNull.intValue()) < -32768 || iIntValue > 32767) {
            return null;
        }
        return Short.valueOf((short) iIntValue);
    }

    public static final Integer toIntOrNull(String receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        return StringsKt.toIntOrNull(receiver$0, 10);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0037 A[LOOP:0: B:20:0x0037->B:30:0x004e, LOOP_START, PHI: r2 r3
      0x0037: PHI (r2v2 int) = (r2v0 int), (r2v4 int) binds: [B:19:0x0035, B:30:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0037: PHI (r3v3 int) = (r3v2 int), (r3v4 int) binds: [B:19:0x0035, B:30:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x004e A[LOOP:0: B:20:0x0037->B:30:0x004e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:38:0x0051 A[SYNTHETIC] */
    public static final Integer toIntOrNull(String receiver$0, int i) {
        int i2;
        int i3;
        int i4;
        int iDigitOf;
        int i5;
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        CharsKt.checkRadix(i);
        int length = receiver$0.length();
        if (length == 0) {
            return null;
        }
        int i6 = 0;
        char cCharAt = receiver$0.charAt(0);
        int i7 = -2147483647;
        if (cCharAt < '0') {
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                i7 = Integer.MIN_VALUE;
                i2 = 1;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                i3 = 0;
                i2 = 1;
            }
            int i8 = i7 / i;
            i4 = length - 1;
            if (i2 <= i4) {
                while (true) {
                    iDigitOf = CharsKt.digitOf(receiver$0.charAt(i2), i);
                    if (iDigitOf >= 0 || i6 < i8 || (i5 = i6 * i) < i7 + iDigitOf) {
                        return null;
                    }
                    i6 = i5 - iDigitOf;
                    if (i2 != i4) {
                        i2++;
                    }
                }
            }
            return i3 != 0 ? Integer.valueOf(i6) : Integer.valueOf(-i6);
        }
        i2 = 0;
        i3 = i2;
        int i9 = i7 / i;
        i4 = length - 1;
        if (i2 <= i4) {
            while (true) {
                iDigitOf = CharsKt.digitOf(receiver$0.charAt(i2), i);
                if (iDigitOf >= 0) {
                    return null;
                }
                i6 = i5 - iDigitOf;
                if (i2 != i4) {
                    i2++;
                }
            }
        }
        if (i3 != 0) {
        }
    }

    public static final Long toLongOrNull(String receiver$0) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        return StringsKt.toLongOrNull(receiver$0, 10);
    }

    public static final Long toLongOrNull(String receiver$0, int i) {
        int i2;
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        CharsKt.checkRadix(i);
        int length = receiver$0.length();
        Long l = null;
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = receiver$0.charAt(0);
        long j = -9223372036854775807L;
        if (cCharAt >= '0') {
            i2 = i3;
        } else {
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                j = Long.MIN_VALUE;
                i3 = 1;
                i2 = i3;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                i2 = 0;
                i3 = 1;
            }
        }
        long j2 = i;
        long j3 = j / j2;
        long j4 = 0;
        int i4 = length - 1;
        if (i3 <= i4) {
            while (true) {
                int iDigitOf = CharsKt.digitOf(receiver$0.charAt(i3), i);
                if (iDigitOf < 0 || j4 < j3) {
                    return l;
                }
                long j5 = j4 * j2;
                int i5 = i3;
                long j6 = iDigitOf;
                if (j5 < j + j6) {
                    return null;
                }
                j4 = j5 - j6;
                if (i5 != i4) {
                    i3 = i5 + 1;
                    l = null;
                }
            }
        }
        return i2 != 0 ? Long.valueOf(j4) : Long.valueOf(-j4);
    }

    public static final Void numberFormatError(String input) {
        Intrinsics.checkParameterIsNotNull(input, "input");
        throw new NumberFormatException("Invalid number format: '" + input + '\'');
    }
}
