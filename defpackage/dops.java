package defpackage;

import android.os.Parcelable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dops implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dops(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dopr doprVar;
        Object doomVar;
        Parcelable doovVar;
        if (fcxyVar instanceof dopr) {
            doprVar = (dopr) fcxyVar;
            int i = doprVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                doprVar.b = i - Integer.MIN_VALUE;
            } else {
                doprVar = new dopr(this, fcxyVar);
            }
        }
        Object obj2 = doprVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = doprVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            eahx eahxVar = (eahx) obj;
            eahxVar.getClass();
            int i3 = eahxVar.b;
            int i4 = 4;
            int i5 = i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? 0 : 3 : 2 : 1 : 4;
            if (i5 == 0) {
                throw null;
            }
            int i6 = i5 - 1;
            if (i6 == 0) {
                eahr eahrVar = i3 == 1 ? (eahr) eahxVar.c : eahr.a;
                eahrVar.getClass();
                evtg evtgVar = eahrVar.b;
                evtgVar.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : evtgVar) {
                    eahz eahzVar = ((eaim) obj3).b;
                    if (eahzVar == null) {
                        eahzVar = eahz.a;
                    }
                    String str = eahzVar.c;
                    Object arrayList = linkedHashMap.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(str, arrayList);
                    }
                    ((List) arrayList).add(obj3);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(fcwa.a(linkedHashMap.size()));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Object key = entry.getKey();
                    if (((List) entry.getValue()).size() != 1) {
                        Object key2 = entry.getKey();
                        Objects.toString(key2);
                        throw new IllegalStateException("Illegal duplicated upload state for ".concat(String.valueOf(key2)));
                    }
                    eaim eaimVar = (eaim) fcva.N((List) entry.getValue());
                    int i7 = eaimVar.c;
                    int i8 = i7 != 0 ? i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != i4 ? 0 : 6 : 5 : i4 : 3 : 2;
                    if (i8 == 0) {
                        i8 = 1;
                    }
                    int i9 = i8 - 2;
                    if (i9 == 1) {
                        doovVar = new doov(eaimVar.d);
                    } else if (i9 == 2) {
                        doovVar = new doot(eaimVar.d);
                    } else if (i9 == 3) {
                        doovVar = new doop(eaimVar.d);
                    } else {
                        if (i9 != i4) {
                            Objects.toString(eaimVar);
                            throw new IllegalStateException("Unhandled proto ".concat(String.valueOf(eaimVar)));
                        }
                        eaid eaidVarB = eaid.b(eaimVar.e);
                        if (eaidVarB == null) {
                            eaidVarB = eaid.UNRECOGNIZED;
                        }
                        eaidVarB.getClass();
                        doovVar = new door(eaidVarB);
                    }
                    linkedHashMap2.put(key, doovVar);
                    i4 = 4;
                }
                doomVar = new doom(linkedHashMap2);
            } else if (i6 == 1) {
                eaht eahtVar = i3 == 2 ? (eaht) eahxVar.c : eaht.a;
                eahtVar.getClass();
                String str2 = eahtVar.b;
                str2.getClass();
                doomVar = new dooj(str2);
            } else {
                if (i6 != 2) {
                    Objects.toString(eahxVar);
                    throw new IllegalStateException("Unsupported proto case for ".concat(eahxVar.toString()));
                }
                eahn eahnVar = i3 == 3 ? (eahn) eahxVar.c : eahn.a;
                eahnVar.getClass();
                int iA = eahm.a(eahnVar.b);
                if (iA == 0) {
                    iA = 1;
                }
                evtg evtgVar2 = eahnVar.c;
                evtgVar2.getClass();
                doomVar = new dooh(iA, doof.a(evtgVar2));
            }
            doprVar.b = 1;
            if (fdpmVar.fO(doomVar, doprVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
