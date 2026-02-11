package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dtcf extends dtbz {
    final /* synthetic */ dtcg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dtcf(dtcg dtcgVar) {
        this.a = dtcgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:41:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x017d A[LOOP:2: B:45:0x0177->B:47:0x017d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a1 A[SYNTHETIC] */
    @Override // defpackage.dtbz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j) {
        boolean z;
        double d;
        Iterator it;
        dtcg dtcgVar;
        double d2;
        Iterator it2;
        double d3;
        dtcg dtcgVar2 = this.a;
        boolean z2 = false;
        dtcgVar2.f = false;
        long j2 = dtcgVar2.d;
        long j3 = j / 1000000;
        if (j2 == -1) {
            j2 = j3;
        }
        dtcgVar2.d = j3;
        if (dtcgVar2.c == 0) {
            return;
        }
        double d4 = (j3 - j2) / 1000.0d;
        if (d4 > 0.064d) {
            d4 = 0.064d;
        }
        Iterator it3 = dtcgVar2.a.iterator();
        while (it3.hasNext()) {
            dtcd dtcdVar = (dtcd) it3.next();
            cvw cvwVar = dtcgVar2.b;
            Boolean bool = (Boolean) cvwVar.get(dtcdVar);
            if (bool != null && bool.booleanValue()) {
                boolean zA = dtcdVar.a();
                if (zA && dtcdVar.k) {
                    dtcgVar = dtcgVar2;
                    z = z2;
                    d = d4;
                    it = it3;
                } else {
                    dtcdVar.m += d4;
                    double d5 = dtcdVar.f;
                    double d6 = dtcdVar.g;
                    double d7 = dtcdVar.h;
                    z = z2;
                    d = d4;
                    double d8 = dtcdVar.d;
                    it = it3;
                    double d9 = d7;
                    double d10 = d6;
                    double d11 = d5;
                    double d12 = dtcdVar.e;
                    double d13 = d8;
                    dtcgVar = dtcgVar2;
                    while (true) {
                        d2 = dtcdVar.m;
                        if (d2 < 0.001d) {
                            break;
                        }
                        dtcdVar.m = d2 - 0.001d;
                        double d14 = dtcdVar.a;
                        double d15 = dtcdVar.j;
                        double d16 = dtcdVar.b;
                        double d17 = ((d15 - d11) * 100.0d) - (d10 * 18.0d);
                        double d18 = d10 + (d17 * 0.001d * 0.5d);
                        double d19 = ((d15 - (d11 + ((d10 * 0.001d) * 0.5d))) * 100.0d) - (d18 * 18.0d);
                        double d20 = d10 + (d19 * 0.001d * 0.5d);
                        double d21 = d11 + (d20 * 0.001d);
                        double d22 = ((d15 - (d11 + ((d18 * 0.001d) * 0.5d))) * 100.0d) - (d20 * 18.0d);
                        double d23 = d10 + (d22 * 0.001d);
                        double d24 = d18 + d20;
                        double d25 = d11 + ((((d10 + (d24 + d24)) + d23) / 6.0d) * 0.001d);
                        double d26 = d19 + d22;
                        double d27 = ((((d17 + (d26 + d26)) + (((d15 - d21) * 100.0d) - (d23 * 18.0d))) / 6.0d) * 0.001d) + d10;
                        if (dtcdVar.l) {
                            d3 = d25;
                            if (dtcd.e(d3, dtcdVar.i, d15)) {
                                dtcdVar.m = 0.0d;
                            }
                        } else {
                            d3 = d25;
                        }
                        d13 = d11;
                        d12 = d10;
                        d11 = d3;
                        d10 = d27;
                        d9 = d21;
                    }
                    dtcdVar.h = d9;
                    dtcdVar.f = d11;
                    dtcdVar.g = d10;
                    dtcdVar.d = d13;
                    dtcdVar.e = d12;
                    if (d2 > 0.0d) {
                        double d28 = d2 / 0.001d;
                        double d29 = 1.0d - d28;
                        d11 = (d11 * d28) + (d13 * d29);
                        dtcdVar.f = d11;
                        dtcdVar.g = (d10 * d28) + (d12 * d29);
                    }
                    double d30 = d11;
                    if (dtcdVar.l) {
                        double d31 = dtcdVar.a;
                        if (dtcd.e(d30, dtcdVar.i, dtcdVar.j)) {
                            double d32 = dtcdVar.a;
                            double d33 = dtcdVar.j;
                            dtcdVar.i = d33;
                            dtcdVar.f = d33;
                            dtcdVar.g = 0.0d;
                            dtcdVar.m = 0.0d;
                            zA = true;
                            boolean z3 = dtcdVar.k;
                            dtcdVar.k = zA;
                            it2 = dtcdVar.c.iterator();
                            while (it2.hasNext()) {
                                ((dtch) it2.next()).a(dtcdVar.f);
                            }
                            if (zA) {
                                d4 = d;
                                z2 = z;
                                it3 = it;
                                dtcgVar2 = dtcgVar;
                            }
                        } else {
                            if (dtcdVar.a()) {
                            }
                            boolean z32 = dtcdVar.k;
                            dtcdVar.k = zA;
                            it2 = dtcdVar.c.iterator();
                            while (it2.hasNext()) {
                            }
                            if (zA) {
                            }
                        }
                    }
                }
                cvwVar.put(dtcdVar, Boolean.valueOf(z));
                r0.c--;
                d4 = d;
                dtcgVar2 = dtcgVar;
                z2 = z;
                it3 = it;
            }
        }
        dtcgVar2.a();
    }
}
