package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class opl {
    public final List a;
    public final Object b;
    public final Object c;
    public final int d;
    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public opl(List list, Object obj, Object obj2, int i, int i2) {
        this.a = list;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = i2;
        if (i < 0 && i != Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Position must be non-negative");
        }
        if (list.isEmpty() && (i > 0 || i2 > 0)) {
            throw new IllegalArgumentException("Initial result cannot be empty if items are present in data set.");
        }
        if (i2 < 0 && i2 != Integer.MIN_VALUE) {
            throw new IllegalArgumentException("List size + position too large, last item in list beyond totalCount.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof opl)) {
            return false;
        }
        opl oplVar = (opl) obj;
        return fdbq.f(this.a, oplVar.a) && fdbq.f(this.b, oplVar.b) && fdbq.f(this.c, oplVar.c) && this.d == oplVar.d && this.e == oplVar.e;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0007: CONSTRUCTOR 
      (r7v0 java.util.List)
      (r8v0 java.lang.Object)
      (r9v0 java.lang.Object)
      (Integer.MIN_VALUE int)
      (Integer.MIN_VALUE int)
     A[MD:(java.util.List, java.lang.Object, java.lang.Object, int, int):void (m)] (LINE:9) call: opl.<init>(java.util.List, java.lang.Object, java.lang.Object, int, int):void type: THIS */
    public /* synthetic */ opl(List list, Object obj, Object obj2) {
        this(list, obj, obj2, Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
