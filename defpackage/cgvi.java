package defpackage;

import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cgvi extends fcyz implements fdau {
    int a;
    final /* synthetic */ cgwb b;
    final /* synthetic */ cgvb c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cgvi(cgwb cgwbVar, cgvb cgvbVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.b = cgwbVar;
        this.c = cgvbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        cgvi cgviVar = new cgvi(this.b, this.c, (fcxy) obj3);
        cgviVar.d = (eahv) obj;
        return cgviVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d1, code lost:
    
        if (r12 != r0) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014a  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Parcelable doojVar;
        Object obj2;
        Iterator<E> it;
        int iA;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            Object obj3 = this.d;
            eahv eahvVar = (eahv) obj3;
            eahp eahpVar = eahvVar.d;
            if (eahpVar == null) {
                eahpVar = eahp.a;
            }
            String str = eahpVar.c;
            str.getClass();
            final doqi doqiVar = new doqi(str);
            obj3.getClass();
            int i2 = eahvVar.b;
            int i3 = i2 != 0 ? i2 != 2 ? i2 != 3 ? 0 : 2 : 1 : 3;
            if (i3 == 0) {
                throw null;
            }
            int i4 = i3 - 1;
            if (i4 == 0) {
                eaht eahtVar = i2 == 2 ? (eaht) eahvVar.c : eaht.a;
                eahtVar.getClass();
                String str2 = eahtVar.b;
                str2.getClass();
                doojVar = new dooj(str2);
            } else {
                if (i4 != 1) {
                    Objects.toString(obj3);
                    throw new IllegalStateException("Unsupported proto case for ".concat(obj3.toString()));
                }
                eahn eahnVar = i2 == 3 ? (eahn) eahvVar.c : eahn.a;
                eahnVar.getClass();
                int iA2 = eahm.a(eahnVar.b);
                if (iA2 == 0) {
                    iA2 = 1;
                }
                evtg evtgVar = (eahvVar.b == 3 ? (eahn) eahvVar.c : eahn.a).c;
                evtgVar.getClass();
                doojVar = new dooh(iA2, doof.a(evtgVar));
            }
            if (doojVar instanceof dooj) {
                cgwb cgwbVar = this.b;
                final String str3 = ((dooj) doojVar).a;
                this.a = 1;
                final cgww cgwwVar = (cgww) cgwbVar;
                if (((Integer) cgwwVar.c.c("GooglePhotosSharingStatePersister#updateSharingStateToCompleteByRequestId", new ejxr() { // from class: cgwh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        ekgb ekgbVarC = cgwv.c(doqiVar);
                        boolean zBooleanValue = ((Boolean) cgwx.b.e()).booleanValue();
                        String str4 = str3;
                        if (zBooleanValue) {
                            cgww cgwwVar2 = cgwwVar;
                            ekgbVarC.getClass();
                            cgwwVar2.b(ekgbVarC, str4);
                        } else {
                            ekgbVarC.getClass();
                            cgww.c(ekgbVarC);
                        }
                        ekgbVarC.getClass();
                        return Integer.valueOf(cgww.d(ekgbVarC, cgwv.d(cgwb.a.a(str4)), cgwv.e()));
                    }
                })).intValue() <= 0 || (objA = cgwwVar.a(this)) != fcylVar) {
                    Object objA = fctx.a;
                }
            } else {
                if (!(doojVar instanceof dooh)) {
                    throw new fctg();
                }
                cgwb cgwbVar2 = this.b;
                this.d = obj3;
                this.a = 2;
                ((cgww) cgwbVar2).c.d("GooglePhotosSharingStateUpdater#updateSharingStateToFailedByRequestId", new Runnable() { // from class: cgwi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        ekgb ekgbVarC = cgwv.c(doqiVar);
                        ekgbVarC.getClass();
                        cgww.d(ekgbVarC, cgwv.d(cgwa.b), cgwv.b());
                    }
                });
                if (fctx.a != fcylVar) {
                    obj2 = obj3;
                    cgvb cgvbVar = this.c;
                    eahv eahvVar2 = (eahv) obj2;
                    evtg evtgVar2 = (eahvVar2.b != 3 ? (eahn) eahvVar2.c : eahn.a).c;
                    evtgVar2.getClass();
                    ArrayList arrayList = new ArrayList(fcva.p(evtgVar2, 10));
                    it = evtgVar2.iterator();
                    while (it.hasNext()) {
                    }
                    iA = eahm.a((eahvVar2.b != 3 ? (eahn) eahvVar2.c : eahn.a).b);
                    if (iA == 0) {
                    }
                    cgvbVar.b(arrayList, iA, true);
                }
            }
            return fcylVar;
        }
        if (i != 1) {
            obj2 = this.d;
            fctl.b(obj);
            cgvb cgvbVar2 = this.c;
            eahv eahvVar22 = (eahv) obj2;
            evtg evtgVar22 = (eahvVar22.b != 3 ? (eahn) eahvVar22.c : eahn.a).c;
            evtgVar22.getClass();
            ArrayList arrayList2 = new ArrayList(fcva.p(evtgVar22, 10));
            it = evtgVar22.iterator();
            while (it.hasNext()) {
                eaid eaidVarB = eaid.b(((eaib) it.next()).c);
                if (eaidVarB == null) {
                    eaidVarB = eaid.UNRECOGNIZED;
                }
                eaidVarB.getClass();
                arrayList2.add(eaidVarB);
            }
            iA = eahm.a((eahvVar22.b != 3 ? (eahn) eahvVar22.c : eahn.a).b);
            if (iA == 0) {
                iA = 1;
            }
            cgvbVar2.b(arrayList2, iA, true);
        } else {
            fctl.b(obj);
            cgvb.c(this.c, null, 0, true, 3);
        }
        return cbcw.i();
    }
}
