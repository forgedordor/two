package defpackage;

import android.os.SystemClock;
import com.google.android.gms.time.dto.ParcelableInstant;
import com.google.android.gms.time.trustedtime.dto.ParcelableClockAdjustmentPeriod;
import j$.util.Objects;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class deir implements degx {
    private final deib a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public deir(deib deibVar) {
        deibVar.getClass();
        this.a = deibVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static long[] b(List list, long j) {
        boolean z;
        Iterator it;
        if (list.isEmpty()) {
            return new long[]{0, 0};
        }
        long jC = 0;
        boolean z2 = true;
        long[] jArr = {0, 0};
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ParcelableClockAdjustmentPeriod parcelableClockAdjustmentPeriod = (ParcelableClockAdjustmentPeriod) it2.next();
            if (Math.abs(jC) >= Math.abs(j)) {
                break;
            }
            long jA = parcelableClockAdjustmentPeriod.a.a();
            if (Math.abs(jC) < Math.abs(jA)) {
                if (Math.abs(jA) >= Math.abs(j)) {
                    break;
                }
                jC = jA;
            }
            long jA2 = parcelableClockAdjustmentPeriod.c.a();
            long jA3 = parcelableClockAdjustmentPeriod.d.a();
            long jA4 = parcelableClockAdjustmentPeriod.b.a();
            long jA5 = dejc.a(jC, jA4);
            if (Math.abs(jA5) > Math.abs(j)) {
                z = z2;
                it = it2;
                jC = dejc.c(j, jC);
                double d = jC / jA4;
                jArr[0] = jArr[0] + ((int) (jA2 * d));
                jArr[z ? 1 : 0] = jArr[z ? 1 : 0] + ((int) (jA3 * d));
            } else {
                z = z2;
                it = it2;
                jArr[0] = jArr[0] + jA2;
                jArr[z ? 1 : 0] = jArr[z ? 1 : 0] + jA3;
                jC = jA5;
            }
            it2 = it;
            z2 = z;
        }
        return jArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    @Override // defpackage.degx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final degv a() {
        Long lValueOf;
        deib deibVar = this.a;
        degq degqVar = deibVar.c;
        deia deiaVar = degqVar.a;
        degq degqVar2 = new degq(deiaVar, SystemClock.elapsedRealtime());
        long jA = deiaVar.a(degqVar, degqVar2);
        ParcelableInstant parcelableInstant = deibVar.b;
        long j = parcelableInstant.a;
        int i = parcelableInstant.b / 1000000;
        if (j < 0 && i > 0) {
            j++;
            i -= 1000;
        }
        long jA2 = dejc.a(dejc.b(j, 1000L) + i, jA);
        long[] jArrB = jA > 0 ? b(deibVar.d, jA) : jA < 0 ? b(deibVar.e, jA) : new long[]{0, 0};
        long j2 = jArrB[0];
        long j3 = jArrB[1];
        long jA3 = dejc.a(jA2, j2);
        if (deiaVar != degqVar2.a) {
            throw new IllegalArgumentException("Ticks must be from the same origin");
        }
        dehs dehsVar = (dehs) deiaVar;
        Long l = dehsVar.a;
        Long lValueOf2 = null;
        if (l == null) {
            lValueOf = null;
        } else {
            long jAbs = Math.abs(deiaVar.a(degqVar, degqVar2));
            if (dehsVar.b != 0 || jAbs <= 86400000) {
                lValueOf = Long.valueOf(dejc.b(l.longValue(), jAbs) / 1000000);
            }
        }
        if (lValueOf != null) {
            long jA4 = dejc.a(lValueOf.longValue(), deibVar.a.a());
            Long.valueOf(jA4).getClass();
            lValueOf2 = Long.valueOf(dejc.a(jA4, j3));
        }
        return new degv(this, jA3, lValueOf2, degqVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.a, ((deir) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Objects.hash(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "TimeSignalAdapter{internalTimeSignal=" + this.a.toString() + "}";
    }
}
