package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.gms.duokit.LookupSingleRemoteReachabilityRequest;
import com.google.android.gms.duokit.LookupSingleRemoteReachabilityResponse;
import com.google.android.gms.duokit.RemoteUserReachability;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csww extends fcyz implements fdat {
    int a;
    final /* synthetic */ cswx b;
    final /* synthetic */ ResolvedRecipient c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csww(fcxy fcxyVar, cswx cswxVar, ResolvedRecipient resolvedRecipient) {
        super(2, fcxyVar);
        this.b = cswxVar;
        this.c = resolvedRecipient;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csww) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        RemoteUserReachability remoteUserReachability;
        aobr aobrVarM;
        fcyl fcylVar = fcyl.a;
        boolean z = true;
        try {
            if (this.a != 0) {
                fctl.b(obj);
            } else {
                fctl.b(obj);
                LookupSingleRemoteReachabilityRequest lookupSingleRemoteReachabilityRequest = new LookupSingleRemoteReachabilityRequest();
                cswx cswxVar = this.b;
                lookupSingleRemoteReachabilityRequest.a = cswx.i(this.c);
                lookupSingleRemoteReachabilityRequest.b = csyh.a.d;
                defn defnVarB = cswxVar.b.b(lookupSingleRemoteReachabilityRequest);
                this.a = 1;
                obj = auwr.a(defnVarB, this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
            }
            remoteUserReachability = ((LookupSingleRemoteReachabilityResponse) obj).a;
            aobrVarM = this.c.m();
        } catch (Exception e) {
            ekrw ekrwVarJ = cswx.a.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/video/BugleVideoCalling2$shouldSendDuoInviteLink$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 141, "BugleVideoCalling2.kt")).q("lookupReachability failed");
        }
        if (!((aobo) aobrVarM).a || ((aobo) aobrVarM).b || remoteUserReachability.b != 1) {
            z = false;
        } else if (remoteUserReachability.c != 1) {
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        csww cswwVar = new csww(fcxyVar, this.b, this.c);
        cswwVar.d = obj;
        return cswwVar;
    }
}
