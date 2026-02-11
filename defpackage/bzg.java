package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bzg implements bzl {
    private final bir b;
    private final bkf c;
    private final int d;
    private final Map e = new HashMap();
    private final Map f = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzg(bir birVar, int i) {
        lcg.b(true, "Not a supported video capabilities source: 0");
        this.b = birVar;
        int i2 = i == 2 ? 2 : 1;
        this.d = i2;
        bkf bkfVarG = birVar.g();
        if (i2 != 2) {
            if (new bxa(bkfVarG, 1).c().isEmpty()) {
                bbs.f("RecorderVideoCapabilities", "Camera EncoderProfilesProvider doesn't contain any supported Quality.");
                bkfVarG = new cha(birVar, Arrays.asList(bxo.d, bxo.c, bxo.b));
            }
            bly blyVar = ccu.a;
            bkf chcVar = new chc(new chb(bkfVarG, blyVar, birVar), blyVar);
            Iterator it = birVar.p().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                azv azvVar = (azv) it.next();
                Integer numValueOf = Integer.valueOf(azvVar.h);
                int i3 = azvVar.i;
                if (numValueOf.equals(3) && i3 == 10) {
                    chcVar = new cba(chcVar);
                    break;
                }
            }
            bkfVarG = new chd(chcVar, birVar, blyVar);
        } else if (!birVar.v()) {
            bkfVarG = bkf.a;
        }
        this.c = bkfVarG;
        for (azv azvVar2 : birVar.p()) {
            bxa bxaVar = new bxa(new cbe(this.c, azvVar2), this.d);
            if (!bxaVar.c().isEmpty()) {
                this.e.put(azvVar2, bxaVar);
            }
        }
        birVar.w();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006f A[EDGE_INSN: B:45:0x006f->B:33:0x006f BREAK  A[LOOP:0: B:14:0x0035->B:46:0x0035], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0035 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bxa a(azv azvVar) {
        Object next;
        if (azvVar.b()) {
            return (bxa) this.e.get(azvVar);
        }
        Map map = this.f;
        if (map.containsKey(azvVar)) {
            return (bxa) map.get(azvVar);
        }
        Set setKeySet = this.e.keySet();
        azvVar.getClass();
        setKeySet.getClass();
        bxa bxaVar = null;
        if (!azvVar.b()) {
            Iterator it = setKeySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                azv azvVar2 = (azv) next;
                lcg.d(azvVar2.b(), "Fully specified range is not actually fully specified.");
                int i = azvVar.i;
                if (i == 0 || i == azvVar2.i) {
                    lcg.d(azvVar2.b(), "Fully specified range is not actually fully specified.");
                    int i2 = azvVar.h;
                    if (i2 == 0) {
                        break;
                    }
                    int i3 = azvVar2.h;
                    if (i2 != 2) {
                        if (i2 != i3) {
                            break;
                        }
                    } else {
                        if (i3 != 1) {
                            break;
                        }
                        i3 = 1;
                        i2 = 2;
                        if (i2 != i3) {
                        }
                    }
                }
            }
            if (next != null) {
            }
        } else if (setKeySet.contains(azvVar)) {
            bxaVar = new bxa(new cbe(this.c, azvVar), this.d);
        }
        map.put(azvVar, bxaVar);
        return bxaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzl
    public final cbg b(Size size, azv azvVar) {
        bxa bxaVarA = a(azvVar);
        if (bxaVarA == null) {
            return null;
        }
        bxo bxoVarA = bxaVarA.a(size);
        bbs.a("CapabilitiesByQuality", a.i(size, bxoVarA, "Using supported quality of ", " for size "));
        if (bxoVarA == bxo.h) {
            return null;
        }
        cbg cbgVarB = bxaVarA.b(bxoVarA);
        if (cbgVarB != null) {
            return cbgVarB;
        }
        throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles for advertised quality.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzl
    public final cbg c(bxo bxoVar, azv azvVar) {
        bxa bxaVarA = a(azvVar);
        if (bxaVarA == null) {
            return null;
        }
        return bxaVarA.b(bxoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzl
    public final List d(azv azvVar) {
        bxa bxaVarA = a(azvVar);
        return bxaVarA == null ? new ArrayList() : bxaVarA.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzl
    public final Set e(bxo bxoVar, azv azvVar) {
        if (this.d != 2) {
            return this.b.q();
        }
        cbg cbgVarC = c(bxoVar, azvVar);
        if (cbgVarC == null) {
            return Collections.EMPTY_SET;
        }
        int iE = 0;
        for (bki bkiVar : cbgVarC.d()) {
            if (bkiVar.e() > iE) {
                iE = bkiVar.e();
            }
        }
        Set<Range> setR = this.b.r(cbgVarC.f().k());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Range range : setR) {
            if (((Integer) range.getUpper()).intValue() <= iE && ((Integer) range.getLower()).equals(range.getUpper())) {
                linkedHashSet.add(range);
            }
        }
        return linkedHashSet;
    }
}
