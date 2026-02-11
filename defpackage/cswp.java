package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cswp extends fcyz implements fdat {
    final /* synthetic */ List a;
    private /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cswp(fcxy fcxyVar, List list) {
        super(2, fcxyVar);
        this.a = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cswp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterator it;
        fctl.b(obj);
        List<ResolvedRecipient> list = this.a;
        boolean z = list instanceof Collection;
        boolean z2 = false;
        if (!z || !list.isEmpty()) {
            for (ResolvedRecipient resolvedRecipient : list) {
                if (resolvedRecipient.g().A() || resolvedRecipient.g().D() || !resolvedRecipient.g().E() || resolvedRecipient.g().z()) {
                    break;
                }
            }
            if (z || !list.isEmpty()) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (!((aobo) ((ResolvedRecipient) it.next()).m()).a) {
                        break;
                    }
                }
                z2 = true;
            } else {
                z2 = true;
            }
        } else if (z) {
            it = list.iterator();
            while (it.hasNext()) {
            }
            z2 = true;
        }
        return Boolean.valueOf(z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cswp cswpVar = new cswp(fcxyVar, this.a);
        cswpVar.b = obj;
        return cswpVar;
    }
}
