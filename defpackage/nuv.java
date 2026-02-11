package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nuv implements nva {
    public static final /* synthetic */ int a = 0;
    private static final eknw b = new ekcc(new ejvr() { // from class: nuu
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.ejvr
        public final Object apply(Object obj) {
            int i = nuv.a;
            return Long.valueOf(nuv.d(((nut) obj).b));
        }
    }, ekno.a);
    private final ekgb c;
    private final long[] d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nuv(List list) {
        int i = ((ekoe) list).c;
        if (i == 1) {
            nut nutVar = (nut) ekis.l(list);
            long jD = d(nutVar.b);
            if (nutVar.c == -9223372036854775807L) {
                this.c = ekgb.r(nutVar.a);
                this.d = new long[]{jD};
                return;
            } else {
                this.c = ekgb.s(nutVar.a, ekoe.a);
                this.d = new long[]{jD, nutVar.c + jD};
                return;
            }
        }
        long[] jArr = new long[i + i];
        this.d = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        ekgb ekgbVarE = ekgb.E(b, list);
        int i2 = 0;
        for (int i3 = 0; i3 < ((ekoe) ekgbVarE).c; i3++) {
            nut nutVar2 = (nut) ekgbVarE.get(i3);
            long jD2 = d(nutVar2.b);
            long j = nutVar2.c + jD2;
            if (i2 != 0) {
                int i4 = i2 - 1;
                long j2 = this.d[i4];
                if (j2 < jD2) {
                    this.d[i2] = jD2;
                    arrayList.add(nutVar2.a);
                    i2++;
                } else if (j2 == jD2 && ((ekgb) arrayList.get(i4)).isEmpty()) {
                    arrayList.set(i4, nutVar2.a);
                } else {
                    mff.f("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.d[i4] = jD2;
                    arrayList.set(i4, nutVar2.a);
                }
            }
            if (nutVar2.c != -9223372036854775807L) {
                this.d[i2] = j;
                arrayList.add(ekoe.a);
                i2++;
            }
        }
        this.c = ekgb.n(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long d(long j) {
        if (j == -9223372036854775807L) {
            return 0L;
        }
        return j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nva
    public final int a() {
        return this.c.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nva
    public final int b(long j) {
        ekgb ekgbVar = this.c;
        int iAk = mgb.ak(this.d, j, false);
        if (iAk < ekgbVar.size()) {
            return iAk;
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nva
    public final long c(int i) {
        mee.a(i < this.c.size());
        return this.d[i];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nva
    public final /* bridge */ /* synthetic */ List e(long j) {
        int iAl = mgb.al(this.d, j, false);
        if (iAl != -1) {
            return (ekgb) this.c.get(iAl);
        }
        int i = ekgb.d;
        return ekoe.a;
    }
}
