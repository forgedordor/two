package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvtc extends fcyz implements fdau {
    /* synthetic */ Object a;
    /* synthetic */ Object b;
    final /* synthetic */ cvtf c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvtc(cvtf cvtfVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.c = cvtfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        cvtc cvtcVar = new cvtc(this.c, (fcxy) obj3);
        cvtcVar.a = (ajlk) obj;
        cvtcVar.b = (ekgb) obj2;
        return cvtcVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010c  */
    /* JADX WARN: Type inference failed for: r13v1, types: [ajlk, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        int i;
        fctl.b(obj);
        ?? r13 = this.a;
        ekgb ekgbVar = (ekgb) this.b;
        int i2 = 5;
        ResolvedRecipient resolvedRecipient = null;
        if (!ekgbVar.isEmpty() && !r13.z()) {
            boolean z = r13.c() == ajlj.ONE_ON_ONE;
            boolean z2 = r13.i() == bvdk.SPAM_FOLDER;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ekqh it = ekgbVar.iterator();
            it.getClass();
            while (it.hasNext()) {
                ResolvedRecipient resolvedRecipient2 = (ResolvedRecipient) it.next();
                if (resolvedRecipient2.z()) {
                    resolvedRecipient2.getClass();
                    arrayList.add(resolvedRecipient2);
                }
                if (resolvedRecipient2.H().b()) {
                    if (resolvedRecipient2.H().d()) {
                        resolvedRecipient2.getClass();
                        arrayList2.add(resolvedRecipient2);
                    } else if (resolvedRecipient2.H().a()) {
                        resolvedRecipient2.getClass();
                        arrayList3.add(resolvedRecipient2);
                    }
                }
            }
            ResolvedRecipient resolvedRecipient3 = (ekgbVar.size() != 1 || arrayList.isEmpty()) ? !arrayList2.isEmpty() ? (ResolvedRecipient) arrayList2.get(0) : !arrayList3.isEmpty() ? (ResolvedRecipient) arrayList3.get(0) : null : (ResolvedRecipient) arrayList.get(0);
            if (resolvedRecipient3 != null) {
                if (z && resolvedRecipient3.z()) {
                    i = 1;
                } else if (resolvedRecipient3.H().d()) {
                    i = 2;
                    if (!z && !z2) {
                        z2 = false;
                        i = (resolvedRecipient3.H().b() || !z2) ? 0 : 4;
                    }
                } else if (resolvedRecipient3.H().b()) {
                }
                if (i != 0) {
                    if (i == 1 || !z) {
                        resolvedRecipient = resolvedRecipient3;
                        i2 = i;
                    } else {
                        if (!this.c.f.d(((ResolvedRecipient) ekgbVar.get(0)).g().G(true).a)) {
                        }
                    }
                }
            } else {
                if (z2) {
                    i = 3;
                    resolvedRecipient3 = null;
                }
                if (i != 0) {
                }
            }
        }
        return new cvtg(resolvedRecipient, i2);
    }
}
