package defpackage;

import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vla extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    /* synthetic */ Object c;
    final /* synthetic */ vlc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vla(vlc vlcVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.d = vlcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        vla vlaVar = new vla(this.d, (fcxy) obj3);
        vlaVar.b = (ekgb) obj;
        vlaVar.c = (ajlk) obj2;
        return vlaVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [ajlk] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        eiju eijuVarB;
        Object obj3;
        final ?? r0;
        fcyl fcylVar = fcyl.a;
        boolean z = false;
        if (this.a == 0) {
            fctl.b(obj);
            ekgb ekgbVar = (ekgb) this.b;
            obj2 = this.c;
            if (!(obj2 instanceof ajts) || ((ajts) obj2).c() != ajlj.ONE_ON_ONE) {
                return null;
            }
            ResolvedRecipient resolvedRecipient = (ResolvedRecipient) fcva.P(ekgbVar);
            if (resolvedRecipient != null && (eijuVarB = resolvedRecipient.E(2).b()) != null) {
                this.b = obj2;
                this.a = 1;
                obj = fdxs.c(eijuVarB, this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
                obj3 = obj2;
            }
            r0 = obj2;
            if (!z) {
                return null;
            }
            final vlc vlcVar = this.d;
            String string = vlcVar.a.getString(R.string.only_send_sms_and_mms);
            string.getClass();
            return new dihq(string, djrr.dN, false, false, false, false, null, false, null, new fdae() { // from class: vkz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    ajts ajtsVar = (ajts) r0;
                    vlc vlcVar2 = vlcVar;
                    auvw.k(vlcVar2.b, null, null, new vlb(ajtsVar, vlcVar2, null), 3);
                    return fctx.a;
                }
            }, 1020);
        }
        ajlk ajlkVar = (ajlk) this.b;
        fctl.b(obj);
        obj3 = ajlkVar;
        anyy anyyVar = (anyy) obj;
        if (anyyVar != null) {
            r0 = obj3;
            if (anyyVar.a()) {
                z = true;
                r0 = obj3;
            }
            if (!z) {
            }
        } else {
            obj2 = obj3;
            r0 = obj2;
            if (!z) {
            }
        }
    }
}
