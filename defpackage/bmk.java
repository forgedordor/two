package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bmk extends bmc {
    private final brz k = new brz();
    private boolean l = true;
    private boolean m = false;
    public final List j = new ArrayList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bml a() {
        Range rangeA;
        if (!this.l) {
            throw new IllegalArgumentException("Unsupported session configuration combination");
        }
        ArrayList arrayList = new ArrayList(this.a);
        if (this.k.a) {
            Collections.sort(arrayList, new Comparator() { // from class: bry
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return brz.a(((bmi) obj).c()) - brz.a(((bmi) obj2).c());
                }
            });
        }
        if (this.h == 1) {
            bjj bjjVar = this.b;
            if (arrayList.size() == 2 && !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    bjz bjzVarC = ((bmi) it.next()).c();
                    bjzVarC.getClass();
                    if (brc.a(bjzVarC)) {
                        Set<bjz> set = bjjVar.a;
                        if (set.isEmpty()) {
                            rangeA = bjjVar.a();
                            if (rangeA != null) {
                                if (((Number) rangeA.getUpper()).intValue() < 120 || !fdbq.f(rangeA.getLower(), rangeA.getUpper())) {
                                    rangeA = null;
                                }
                                if (rangeA != null) {
                                    Range range = new Range(30, rangeA.getUpper());
                                    bbs.a("HighSpeedFpsModifier", a.i(range, rangeA, "Modified high-speed FPS range from ", " to "));
                                    bjjVar.j(range);
                                }
                            }
                        } else {
                            for (bjz bjzVar : set) {
                                bjzVar.getClass();
                                if (brc.a(bjzVar)) {
                                    break;
                                }
                            }
                            rangeA = bjjVar.a();
                            if (rangeA != null) {
                            }
                        }
                    }
                }
            }
        }
        return new bml(arrayList, new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.e), this.b.b(), this.j.isEmpty() ? null : new bmf() { // from class: bmj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.bmf
            public final void a(bml bmlVar) {
                Iterator it2 = this.a.j.iterator();
                while (it2.hasNext()) {
                    ((bmf) it2.next()).a(bmlVar);
                }
            }
        }, this.g, this.h, this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(bml bmlVar) {
        bjl bjlVar = bmlVar.g;
        int i = bjlVar.f;
        if (i != -1) {
            this.m = true;
            bjj bjjVar = this.b;
            bjjVar.b = bml.a(i, bjjVar.b);
        }
        Range rangeD = bjlVar.d();
        Range range = bms.h;
        if (!rangeD.equals(range)) {
            bjj bjjVar2 = this.b;
            if (bjjVar2.a().equals(range)) {
                bjjVar2.j(rangeD);
            } else if (!bjjVar2.a().equals(rangeD)) {
                this.l = false;
                bbs.a("ValidatingBuilder", "Different ExpectedFrameRateRange values");
            }
        }
        int iB = bjlVar.b();
        if (iB != 0) {
            this.b.l(iB);
        }
        int iC = bjlVar.c();
        if (iC != 0) {
            this.b.m(iC);
        }
        bmx bmxVar = bjlVar.j;
        bjj bjjVar3 = this.b;
        bjjVar3.e.b.putAll(bmxVar.b);
        this.c.addAll(bmlVar.c);
        this.d.addAll(bmlVar.d);
        bjjVar3.c(bmlVar.e());
        this.e.addAll(bmlVar.e);
        bmf bmfVar = bmlVar.f;
        if (bmfVar != null) {
            this.j.add(bmfVar);
        }
        InputConfiguration inputConfiguration = bmlVar.i;
        if (inputConfiguration != null) {
            this.g = inputConfiguration;
        }
        Set<bmi> set = this.a;
        set.addAll(bmlVar.a);
        Set set2 = bjjVar3.a;
        set2.addAll(bjlVar.e());
        ArrayList arrayList = new ArrayList();
        for (bmi bmiVar : set) {
            arrayList.add(bmiVar.c());
            Iterator it = bmiVar.d().iterator();
            while (it.hasNext()) {
                arrayList.add((bjz) it.next());
            }
        }
        if (!arrayList.containsAll(set2)) {
            bbs.a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
            this.l = false;
        }
        int i2 = bmlVar.h;
        int i3 = this.h;
        if (i2 != i3 && i2 != 0 && i3 != 0) {
            bbs.a("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
            this.l = false;
        } else if (i2 != 0) {
            this.h = i2;
        }
        bmi bmiVar2 = bmlVar.b;
        if (bmiVar2 != null) {
            bmi bmiVar3 = this.i;
            if (bmiVar3 == bmiVar2 || bmiVar3 == null) {
                this.i = bmiVar2;
            } else {
                bbs.a("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                this.l = false;
            }
        }
        bjjVar3.f(bjlVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        return this.m && this.l;
    }
}
