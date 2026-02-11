package defpackage;

import j$.time.Duration;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnxt {
    public final cnxu a;
    public final boolean b;
    public final Instant c;
    public final int d;
    public final int e;
    public final Duration f;
    public final Duration g;
    public final int h;
    public final int i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public cnxt() {
        this(null, 0 == true ? 1 : 0, 511);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ cnxt a(cnxt cnxtVar, cnxu cnxuVar) {
        boolean z = cnxtVar.b;
        Instant instant = cnxtVar.c;
        int i = cnxtVar.d;
        int i2 = cnxtVar.e;
        Duration duration = cnxtVar.f;
        Duration duration2 = cnxtVar.g;
        int i3 = cnxtVar.h;
        int i4 = cnxtVar.i;
        cnxuVar.getClass();
        return new cnxt(cnxuVar, z, instant, i, i2, duration, duration2, i3, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cnxt)) {
            return false;
        }
        cnxt cnxtVar = (cnxt) obj;
        return this.a == cnxtVar.a && this.b == cnxtVar.b && fdbq.f(this.c, cnxtVar.c) && this.d == cnxtVar.d && this.e == cnxtVar.e && fdbq.f(this.f, cnxtVar.f) && fdbq.f(this.g, cnxtVar.g) && this.h == cnxtVar.h && this.i == cnxtVar.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Instant instant = this.c;
        return ((((((((((((((iHashCode + (true != this.b ? 1237 : 1231)) * 31) + (instant == null ? 0 : instant.hashCode())) * 31) + this.d) * 31) + this.e) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h) * 31) + this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "BatchStats(status=" + this.a + ", isFinalBatch=" + this.b + ", lastScannedMessageTime=" + this.c + ", messagesSyncedCount=" + this.d + ", messagesUpdatedCount=" + this.e + ", transactionTime=" + this.f + ", totalBatchTime=" + this.g + ", remoteTotal=" + this.h + ", localTotal=" + this.i + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public cnxt(cnxu cnxuVar, boolean z, Instant instant, int i, int i2, Duration duration, Duration duration2, int i3, int i4) {
        cnxuVar.getClass();
        duration.getClass();
        duration2.getClass();
        this.a = cnxuVar;
        this.b = z;
        this.c = instant;
        this.d = i;
        this.e = i2;
        this.f = duration;
        this.g = duration2;
        this.h = i3;
        this.i = i4;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x001e: CONSTRUCTOR 
      (wrap:cnxu:0x0006: TERNARY null = ((wrap:int:0x0000: ARITH (r13v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap:cnxu:0x0004: SGET  A[WRAPPED] (LINE:3) cnxu.a cnxu) : (r11v0 cnxu))
      false
      (null j$.time.Instant)
      (0 int)
      (0 int)
      (wrap:j$.time.Duration:0x000f: TERNARY null = ((wrap:int:0x0007: ARITH (r13v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x000b: SGET  A[WRAPPED] j$.time.Duration.ZERO j$.time.Duration) : (null j$.time.Duration))
      (wrap:j$.time.Duration:?: TERNARY null = ((wrap:int:0x0010: ARITH (r13v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (wrap:j$.time.Duration:0x0014: SGET  A[WRAPPED] (LINE:4) j$.time.Duration.ZERO j$.time.Duration) : (r12v0 j$.time.Duration))
      (0 int)
      (0 int)
     A[MD:(cnxu, boolean, j$.time.Instant, int, int, j$.time.Duration, j$.time.Duration, int, int):void (m)] (LINE:5) call: cnxt.<init>(cnxu, boolean, j$.time.Instant, int, int, j$.time.Duration, j$.time.Duration, int, int):void type: THIS */
    public /* synthetic */ cnxt(cnxu cnxuVar, Duration duration, int i) {
        this((i & 1) != 0 ? cnxu.a : cnxuVar, false, null, 0, 0, (i & 32) != 0 ? Duration.ZERO : null, (i & 64) != 0 ? Duration.ZERO : duration, 0, 0);
    }
}
