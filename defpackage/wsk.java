package defpackage;

import android.net.Uri;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wsk implements wsl {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/persistence/projected/Attachments");
    public final fcyh a;
    private final dlwc c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wsk(fcyh fcyhVar, dlwc dlwcVar, vuc vucVar) {
        fcyhVar.getClass();
        vucVar.getClass();
        this.a = fcyhVar;
        this.c = dlwcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final wry f(List list) {
        wrv wrvVarA;
        wrx wrxVar = (wrx) wry.a.createBuilder();
        wrxVar.getClass();
        DesugarCollections.unmodifiableList(((wry) wrxVar.instance).c).getClass();
        ArrayList<vvr> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            vvs vvsVar = (vvs) it.next();
            vvr vvrVar = vvsVar instanceof vvr ? (vvr) vvsVar : null;
            if (vvrVar != null) {
                arrayList.add(vvrVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (vvr vvrVar2 : arrayList) {
            try {
                wru wruVar = (wru) wrv.a.createBuilder();
                wruVar.getClass();
                wrw.c(this.c.a(vvrVar2.a), wruVar);
                Uri uri = vvrVar2.b.c;
                if (uri != null) {
                    wrw.b(uri.toString(), wruVar);
                }
                wrvVarA = wrw.a(wruVar);
            } catch (dlwa e) {
                ekrw ekrwVarI = b.i();
                ekrwVarI.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ((ekrd) ekrwVarI).g(e).h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/persistence/projected/Attachments", "trySerialize", 113, "Attachments.kt")).t("Failed to serialize %s", vvrVar2);
                wrvVarA = null;
            }
            if (wrvVarA != null) {
                arrayList2.add(wrvVarA);
            }
        }
        wrz.b(arrayList2, wrxVar);
        return wrz.a(wrxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wsl
    public final Object a(vvv vvvVar, bpbj bpbjVar, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.a), new wsi(null, vvvVar, bpbjVar, this), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dlul dlulVar, fcxy fcxyVar) throws Throwable {
        wsj wsjVar;
        if (fcxyVar instanceof wsj) {
            wsjVar = (wsj) fcxyVar;
            int i = wsjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wsjVar.c = i - Integer.MIN_VALUE;
            } else {
                wsjVar = new wsj(this, fcxyVar);
            }
        }
        Object objE = wsjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wsjVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objE);
                dlwc dlwcVar = this.c;
                wsjVar.d = dlulVar;
                wsjVar.c = 1;
                final String str = dlulVar.c;
                str.getClass();
                final int i3 = dlulVar.d;
                Object obj = dlwcVar.a.get(new dlwf() { // from class: dlwb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dlwf
                    public final /* synthetic */ int a() {
                        return i3;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.annotation.Annotation
                    public final /* synthetic */ Class annotationType() {
                        return dlwf.class;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dlwf
                    public final /* synthetic */ String b() {
                        return str;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.annotation.Annotation
                    public final boolean equals(Object obj2) {
                        if (!(obj2 instanceof dlwf)) {
                            return false;
                        }
                        dlwf dlwfVar = (dlwf) obj2;
                        return fdbq.f(str, dlwfVar.b()) && i3 == dlwfVar.a();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.annotation.Annotation
                    public final int hashCode() {
                        return (str.hashCode() ^ 428460789) + (i3 ^ 1704546088);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.annotation.Annotation
                    public final String toString() {
                        return "@com.google.android.libraries.compose.attachments.serialization.annotations.AttachmentDeserializerKey(name=" + str + ", version=" + i3 + ")";
                    }
                });
                dlvz dlvzVar = obj instanceof dlvz ? (dlvz) obj : null;
                if (dlvzVar == null) {
                    throw new dlwa("No AttachmentDeserializer found for " + dlulVar.c + " with version " + dlulVar.d + ".");
                }
                evqs evqsVar = dlulVar.e;
                evqsVar.getClass();
                objE = dlvzVar.e(evqsVar, wsjVar);
                if (objE == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dlul dlulVar2 = wsjVar.d;
                fctl.b(objE);
            }
            return (dltd) objE;
        } catch (dlwa e) {
            ekrw ekrwVarI = b.i();
            ekrwVarI.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ((ekrd) ekrwVarI).g(e).h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/persistence/projected/Attachments", "tryDeserialize", 92, "Attachments.kt")).t("Failed to deserialize %s", dlulVar);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wsl
    public final void c(bpbl bpblVar, vvw vvwVar) {
        vvwVar.getClass();
        bpblVar.b(f(vvwVar.b));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wsl
    public final void d(bpcv bpcvVar, vvw vvwVar) {
        wry wryVarF = f(vvwVar.b);
        int iIntValue = bpcy.c().intValue();
        int iIntValue2 = bpcy.c().intValue();
        if (iIntValue2 < 59420) {
            dqru.x("attachments", iIntValue2);
        }
        if (iIntValue >= 59420) {
            bpcvVar.a.put("attachments", wryVarF.toByteArray());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wsl
    public final boolean e(wsa wsaVar) {
        return wsaVar.a(new fdap() { // from class: wsg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                vvw vvwVar = (vvw) obj;
                vvwVar.getClass();
                return vvwVar.b;
            }
        });
    }
}
