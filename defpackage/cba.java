package defpackage;

import android.util.Rational;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cba implements bkf {
    private final bkf c;
    private final Map d = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cba(bkf bkfVar) {
        this.c = bkfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ea  */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [bkj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final bkj c(int i) {
        bki bkiVar;
        bhg bhgVar;
        int i2;
        bhg bhgVar2;
        String str;
        cgt cgtVarJ;
        ?? E;
        Map map = this.d;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            return (bkj) map.get(numValueOf);
        }
        bkf bkfVar = this.c;
        if (!bkfVar.b(i)) {
            return null;
        }
        bkj bkjVarC = ((chc) bkfVar).c(i);
        if (bkjVarC == null) {
            E = 0;
        } else {
            ArrayList arrayList = new ArrayList(bkjVarC.d());
            Iterator it = bkjVarC.d().iterator();
            while (true) {
                if (!it.hasNext()) {
                    bkiVar = null;
                    break;
                }
                bkiVar = (bki) it.next();
                if (bkiVar.f() == 0) {
                    break;
                }
            }
            if (bkiVar == null) {
                bhgVar2 = null;
                bhgVar = null;
            } else {
                int iD = bkiVar.d();
                String strJ = bkiVar.j();
                int iH = bkiVar.h();
                int iF = bkiVar.f();
                int i3 = iF != 1 ? 2 : iH;
                if (iF != 1) {
                    strJ = "video/hevc";
                }
                String str2 = strJ;
                if (iF != 1) {
                    iD = 5;
                }
                int i4 = iD;
                int iB = bkiVar.b();
                int iA = bkiVar.a();
                if (iA == 10) {
                    i2 = iB;
                    bhgVar = null;
                } else {
                    int iDoubleValue = (int) (iB * new Rational(10, iA).doubleValue());
                    if (bbs.h("BackupHdrProfileEncoderProfilesProvider")) {
                        bhgVar = null;
                        bbs.a("BackupHdrProfileEncoderProfilesProvider", String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) = %d", Integer.valueOf(iB), 10, Integer.valueOf(iA), Integer.valueOf(iDoubleValue)));
                    } else {
                        bhgVar = null;
                    }
                    i2 = iDoubleValue;
                }
                bhgVar2 = new bhg(i4, str2, i2, bkiVar.e(), bkiVar.i(), bkiVar.g(), i3, 10, bkiVar.c(), 1);
            }
            if (bhgVar2 != null && (cgtVarJ = cgv.j((str = bhgVar2.b))) != null) {
                int i5 = bhgVar2.e;
                int i6 = bhgVar2.f;
                if (cgtVarJ.i(i5, i6)) {
                    int i7 = bhgVar2.c;
                    int iIntValue = ((Integer) cgtVarJ.c().clamp(Integer.valueOf(i7))).intValue();
                    if (iIntValue != i7) {
                        bhgVar2 = new bhg(bhgVar2.a, str, iIntValue, bhgVar2.d, i5, i6, bhgVar2.g, bhgVar2.h, bhgVar2.i, bhgVar2.j);
                    }
                } else {
                    bhgVar2 = bhgVar;
                }
                if (bhgVar2 != null) {
                    arrayList.add(bhgVar2);
                }
                E = arrayList.isEmpty() ? bhgVar : bkh.e(bkjVarC.a(), bkjVarC.b(), bkjVarC.c(), arrayList);
            }
        }
        map.put(Integer.valueOf(i), E);
        return E;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkf
    public final bkj a(int i) {
        return c(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkf
    public final boolean b(int i) {
        return this.c.b(i) && c(i) != null;
    }
}
