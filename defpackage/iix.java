package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class iix {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x003a: CONSTRUCTOR 
      (r18v0 java.util.List)
      (null java.util.List)
      (wrap:long:0x0033: ARITH (wrap:long:0x0028: ARITH (wrap:int:0x0009: INVOKE 
      (wrap:float:?: TERNARY null = ((wrap:int:0x0000: ARITH (r21v0 int) & (2 int) A[WRAPPED] (LINE:1)) != (0 int)) ? (0.0f float) : (r19v0 float))
     STATIC call: java.lang.Float.floatToRawIntBits(float):int A[DONT_GENERATE, MD:(float):int (c), REMOVE, WRAPPED] (LINE:10)) << (32 long) A[WRAPPED] (LINE:41)) | (wrap:long:0x002e: ARITH (wrap:int:0x000e: INVOKE (0.0f float) STATIC call: java.lang.Float.floatToRawIntBits(float):int A[DONT_GENERATE, MD:(float):int (c), REMOVE, WRAPPED] (LINE:15)) & (4294967295L long) A[WRAPPED] (LINE:47)) A[WRAPPED] (LINE:52))
      (wrap:long:0x0035: ARITH (wrap:long:0x0031: ARITH (wrap:int:0x001c: INVOKE 
      (wrap:float:?: TERNARY null = ((wrap:int:0x0013: ARITH (r21v0 int) & (4 int) A[WRAPPED] (LINE:20)) != (0 int)) ? (Float.POSITIVE_INFINITY float) : (r20v0 float))
     STATIC call: java.lang.Float.floatToRawIntBits(float):int A[DONT_GENERATE, MD:(float):int (c), REMOVE, WRAPPED] (LINE:29)) << (32 long) A[WRAPPED] (LINE:50)) | (wrap:long:0x0032: ARITH (wrap:int:0x0021: INVOKE (0.0f float) STATIC call: java.lang.Float.floatToRawIntBits(float):int A[DONT_GENERATE, MD:(float):int (c), REMOVE, WRAPPED] (LINE:34)) & (4294967295L long) A[WRAPPED] (LINE:51)) A[WRAPPED] (LINE:54))
     A[MD:(java.util.List, java.util.List, long, long):void (m)] (LINE:59) call: ijt.<init>(java.util.List, java.util.List, long, long):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ iiy a(List list, float f, float f2, int i) {
        return new ijt(list, null, (Float.floatToRawIntBits((i & 2) != 0 ? 0.0f : f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits((i & 4) != 0 ? Float.POSITIVE_INFINITY : f2) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ iiy b(List list, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 9187343241974906880L;
        }
        long j3 = j2;
        if ((i & 2) != 0) {
            j = 0;
        }
        return new ijt(list, null, j, j3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ iiy c(List list, long j, float f, int i) {
        if ((i & 4) != 0) {
            f = Float.POSITIVE_INFINITY;
        }
        if ((i & 2) != 0) {
            j = 9205357640488583168L;
        }
        return new ikg(list, j, f);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x003a: CONSTRUCTOR 
      (r18v0 java.util.List)
      (null java.util.List)
      (wrap:long:0x0033: ARITH (wrap:long:0x0028: ARITH (wrap:int:0x0001: INVOKE (0.0f float) STATIC call: java.lang.Float.floatToRawIntBits(float):int A[DONT_GENERATE, MD:(float):int (c), REMOVE, WRAPPED] (LINE:2)) << (32 long) A[WRAPPED] (LINE:41)) | (wrap:long:0x002e: ARITH (wrap:int:0x000e: INVOKE 
      (wrap:float:?: TERNARY null = ((wrap:int:0x0006: ARITH (r21v0 int) & (2 int) A[WRAPPED] (LINE:7)) != (0 int)) ? (0.0f float) : (r19v0 float))
     STATIC call: java.lang.Float.floatToRawIntBits(float):int A[DONT_GENERATE, MD:(float):int (c), REMOVE, WRAPPED] (LINE:15)) & (4294967295L long) A[WRAPPED] (LINE:47)) A[WRAPPED] (LINE:52))
      (wrap:long:0x0035: ARITH (wrap:long:0x002f: ARITH (wrap:int:0x0013: INVOKE (0.0f float) STATIC call: java.lang.Float.floatToRawIntBits(float):int A[DONT_GENERATE, MD:(float):int (c), REMOVE, WRAPPED] (LINE:20)) << (32 long) A[WRAPPED] (LINE:48)) | (wrap:long:0x0032: ARITH (wrap:int:0x0021: INVOKE 
      (wrap:float:?: TERNARY null = ((wrap:int:0x0018: ARITH (r21v0 int) & (4 int) A[WRAPPED] (LINE:25)) != (0 int)) ? (Float.POSITIVE_INFINITY float) : (r20v0 float))
     STATIC call: java.lang.Float.floatToRawIntBits(float):int A[DONT_GENERATE, MD:(float):int (c), REMOVE, WRAPPED] (LINE:34)) & (4294967295L long) A[WRAPPED] (LINE:51)) A[WRAPPED] (LINE:54))
     A[MD:(java.util.List, java.util.List, long, long):void (m)] (LINE:59) call: ijt.<init>(java.util.List, java.util.List, long, long):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ iiy d(List list, float f, float f2, int i) {
        return new ijt(list, null, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits((i & 2) != 0 ? 0.0f : f) & 4294967295L), (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits((i & 4) != 0 ? Float.POSITIVE_INFINITY : f2) & 4294967295L));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ iiy e(fcti[] fctiVarArr) {
        fcti[] fctiVarArr2 = (fcti[]) Arrays.copyOf(fctiVarArr, fctiVarArr.length);
        long jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
        long jFloatToRawIntBits2 = Float.floatToRawIntBits(0.0f);
        long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
        long jFloatToRawIntBits4 = Float.floatToRawIntBits(Float.POSITIVE_INFINITY);
        ArrayList arrayList = new ArrayList(fctiVarArr2.length);
        for (fcti fctiVar : fctiVarArr2) {
            arrayList.add(new ije(((ije) fctiVar.b).i));
        }
        ArrayList arrayList2 = new ArrayList(fctiVarArr2.length);
        for (fcti fctiVar2 : fctiVarArr2) {
            arrayList2.add(Float.valueOf(((Number) fctiVar2.a).floatValue()));
        }
        return new ijt(arrayList, arrayList2, (jFloatToRawIntBits << 32) | (4294967295L & jFloatToRawIntBits2), (jFloatToRawIntBits3 << 32) | (jFloatToRawIntBits4 & 4294967295L));
    }
}
